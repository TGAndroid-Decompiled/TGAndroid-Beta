package defpackage;

import java.util.Locale;
public final class byc implements Runnable {
    public final byte a;
    public final jyc b;

    public byc(jyc jycVar, byte b) {
        this.a = b;
        this.b = jycVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        jyc jycVar = this.b;
        switch (b) {
            case 0:
                jycVar.i(true);
                return;
            case 1:
                if (jycVar.c == 2) {
                    if (jycVar.y == 0) {
                        cg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(jycVar.y);
                    sb.append(" in=");
                    sb.append(jycVar.w);
                    sb.append("B out=");
                    sb.append(jycVar.x);
                    sb.append("B (ratio ");
                    if (jycVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(jycVar.w / jycVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (jycVar.F == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    ss9.r(str2, sb);
                    return;
                }
                return;
            case 2:
                if (jycVar.c == 2) {
                    jycVar.x();
                    return;
                }
                return;
            case 3:
                jycVar.v();
                gw1 gw1Var = jycVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new oya());
                    return;
                }
                return;
            default:
                if (jycVar.c != 4) {
                    z = false;
                }
                jycVar.j("field send preview", false);
                ayc aycVar = jycVar.O;
                if (aycVar != null) {
                    kwc kwcVar = new kwc(jycVar, aycVar, (byte) 2);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    bm.g3(kwcVar, j);
                    return;
                }
                return;
        }
    }
}
