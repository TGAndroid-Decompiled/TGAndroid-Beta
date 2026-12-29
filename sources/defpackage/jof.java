package defpackage;

import java.util.Locale;
public final class jof implements Runnable {
    public final byte a;
    public final sof b;

    public jof(sof sofVar, byte b) {
        this.a = b;
        this.b = sofVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        sof sofVar = this.b;
        switch (b) {
            case 0:
                sofVar.e(true);
                return;
            case 1:
                if (sofVar.c == 2) {
                    if (sofVar.y == 0) {
                        ug4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(sofVar.y);
                    sb.append(" in=");
                    sb.append(sofVar.w);
                    sb.append("B out=");
                    sb.append(sofVar.x);
                    sb.append("B (ratio ");
                    if (sofVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(sofVar.w / sofVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (sofVar.I == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    y69.r(str2, sb);
                    return;
                }
                return;
            case 2:
                if (sofVar.c == 2) {
                    sofVar.v();
                    return;
                }
                return;
            case 3:
                sofVar.t();
                yv1 yv1Var = sofVar.b.a.H3;
                if (yv1Var != null) {
                    yv1Var.presentFragment(new sya());
                    return;
                }
                return;
            default:
                if (sofVar.c != 4) {
                    z = false;
                }
                sofVar.f("field send preview", false);
                iof iofVar = sofVar.R;
                if (iofVar != null) {
                    lkf lkfVar = new lkf(sofVar, iofVar, (byte) 7);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    nm.i3(lkfVar, j);
                    return;
                }
                return;
        }
    }
}
