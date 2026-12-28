package defpackage;

import java.util.Locale;
public final class okf implements Runnable {
    public final byte a;
    public final ykf b;

    public okf(ykf ykfVar, byte b) {
        this.a = b;
        this.b = ykfVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        ykf ykfVar = this.b;
        switch (b) {
            case 0:
                ykfVar.e(true);
                return;
            case 1:
                if (ykfVar.c == 2) {
                    if (ykfVar.y == 0) {
                        tg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(ykfVar.y);
                    sb.append(" in=");
                    sb.append(ykfVar.w);
                    sb.append("B out=");
                    sb.append(ykfVar.x);
                    sb.append("B (ratio ");
                    if (ykfVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(ykfVar.w / ykfVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (ykfVar.I == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    g59.r(str2, sb);
                    return;
                }
                return;
            case 2:
                if (ykfVar.c == 2) {
                    ykfVar.v();
                    return;
                }
                return;
            case 3:
                ykfVar.t();
                yv1 yv1Var = ykfVar.b.a.H3;
                if (yv1Var != null) {
                    yv1Var.presentFragment(new xwa());
                    return;
                }
                return;
            default:
                if (ykfVar.c != 4) {
                    z = false;
                }
                ykfVar.f("field send preview", false);
                nkf nkfVar = ykfVar.R;
                if (nkfVar != null) {
                    qkf qkfVar = new qkf(ykfVar, nkfVar, (byte) 0);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    nm.i3(qkfVar, j);
                    return;
                }
                return;
        }
    }
}
