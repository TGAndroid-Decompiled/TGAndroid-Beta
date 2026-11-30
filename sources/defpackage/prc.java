package defpackage;

import android.util.Log;
import java.util.Locale;
public final class prc implements Runnable {
    public final byte a;
    public final wrc b;

    public prc(wrc wrcVar, byte b) {
        this.a = b;
        this.b = wrcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        byte b = this.a;
        wrc wrcVar = this.b;
        switch (b) {
            case 0:
                if (wrcVar.c == 2) {
                    if (wrcVar.y == 0) {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                    sb.append(wrcVar.y);
                    sb.append(" in=");
                    sb.append(wrcVar.w);
                    sb.append("B out=");
                    sb.append(wrcVar.x);
                    sb.append("B (ratio ");
                    if (wrcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(wrcVar.w / wrcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = wrcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    ls2.w(sb, str2, "VoiceLive");
                    return;
                }
                return;
            case 1:
                wrcVar.n("field send preview");
                return;
            case 2:
                if (wrcVar.c == 2) {
                    wrcVar.v();
                    return;
                }
                return;
            default:
                wrcVar.u();
                cv1 cv1Var = wrcVar.b.a.E3;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new qsa());
                    return;
                }
                return;
        }
    }
}
