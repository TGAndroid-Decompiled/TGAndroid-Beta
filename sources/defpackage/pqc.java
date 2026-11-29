package defpackage;

import android.util.Log;
import java.util.Locale;
public final class pqc implements Runnable {
    public final byte a;
    public final wqc b;

    public pqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        byte b = this.a;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                if (wqcVar.c == 2) {
                    if (wqcVar.y == 0) {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                    sb.append(wqcVar.y);
                    sb.append(" in=");
                    sb.append(wqcVar.w);
                    sb.append("B out=");
                    sb.append(wqcVar.x);
                    sb.append("B (ratio ");
                    if (wqcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(wqcVar.w / wqcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = wqcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    ht2.x(sb, str2, "VoiceLive");
                    return;
                }
                return;
            case 1:
                wqcVar.n("field send preview");
                return;
            case 2:
                if (wqcVar.c == 2) {
                    wqcVar.v();
                    return;
                }
                return;
            default:
                wqcVar.u();
                zv1 zv1Var = wqcVar.b.a.E3;
                if (zv1Var != null) {
                    zv1Var.presentFragment(new rra());
                    return;
                }
                return;
        }
    }
}
