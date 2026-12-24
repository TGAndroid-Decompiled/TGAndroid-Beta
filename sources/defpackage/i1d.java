package defpackage;

import java.util.Locale;
public final class i1d implements Runnable {
    public final byte a;
    public final q1d b;

    public i1d(q1d q1dVar, byte b) {
        this.a = b;
        this.b = q1dVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        q1d q1dVar = this.b;
        switch (b) {
            case 0:
                q1dVar.k(true);
                return;
            case 1:
                if (q1dVar.c == 2) {
                    if (q1dVar.y == 0) {
                        zf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(q1dVar.y);
                    sb.append(" in=");
                    sb.append(q1dVar.w);
                    sb.append("B out=");
                    sb.append(q1dVar.x);
                    sb.append("B (ratio ");
                    if (q1dVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(q1dVar.w / q1dVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (q1dVar.F == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    nu9.s(str2, sb);
                    return;
                }
                return;
            case 2:
                if (q1dVar.c == 2) {
                    q1dVar.x();
                    return;
                }
                return;
            case 3:
                q1dVar.v();
                zv1 zv1Var = q1dVar.b.a.E3;
                if (zv1Var != null) {
                    zv1Var.presentFragment(new m0b());
                    return;
                }
                return;
            default:
                if (q1dVar.c != 4) {
                    z = false;
                }
                q1dVar.l("field send preview", false);
                h1d h1dVar = q1dVar.O;
                if (h1dVar != null) {
                    dtc dtcVar = new dtc(q1dVar, h1dVar, (byte) 18);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    bm.h3(dtcVar, j);
                    return;
                }
                return;
        }
    }
}
