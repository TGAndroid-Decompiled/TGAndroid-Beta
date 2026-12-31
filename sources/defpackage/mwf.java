package defpackage;

import java.util.Locale;
public final class mwf implements Runnable {
    public final byte a;
    public final vwf b;

    public mwf(vwf vwfVar, byte b) {
        this.a = b;
        this.b = vwfVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        vwf vwfVar = this.b;
        switch (b) {
            case 0:
                vwfVar.f(true);
                return;
            case 1:
                if (vwfVar.c == 2) {
                    if (vwfVar.y == 0) {
                        qe4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(vwfVar.y);
                    sb.append(" in=");
                    sb.append(vwfVar.w);
                    sb.append("B out=");
                    sb.append(vwfVar.x);
                    sb.append("B (ratio ");
                    if (vwfVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(vwfVar.w / vwfVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (vwfVar.I == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    dd8.q(str2, sb);
                    return;
                }
                return;
            case 2:
                if (vwfVar.c == 2) {
                    vwfVar.x();
                    return;
                }
                return;
            case 3:
                vwfVar.v();
                wu1 wu1Var = vwfVar.b.a.H3;
                if (wu1Var != null) {
                    wu1Var.presentFragment(new asa());
                    return;
                }
                return;
            default:
                if (vwfVar.c != 4) {
                    z = false;
                }
                vwfVar.j("field send preview", false);
                lwf lwfVar = vwfVar.R;
                if (lwfVar != null) {
                    psf psfVar = new psf(vwfVar, lwfVar, (byte) 7);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    pm.i3(psfVar, j);
                    return;
                }
                return;
        }
    }
}
