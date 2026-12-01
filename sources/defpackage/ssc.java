package defpackage;

import android.util.Log;
import java.util.Locale;
public final class ssc implements Runnable {
    public final byte a;
    public final zsc b;

    public ssc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        byte b = this.a;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                if (zscVar.c == 2) {
                    if (zscVar.y == 0) {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                    sb.append(zscVar.y);
                    sb.append(" in=");
                    sb.append(zscVar.w);
                    sb.append("B out=");
                    sb.append(zscVar.x);
                    sb.append("B (ratio ");
                    if (zscVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(zscVar.w / zscVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = zscVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    et2.w(sb, str2, "VoiceLive");
                    return;
                }
                return;
            case 1:
                zscVar.n("field send preview");
                return;
            case 2:
                if (zscVar.c == 2) {
                    zscVar.v();
                    return;
                }
                return;
            default:
                zscVar.u();
                ov1 ov1Var = zscVar.b.a.E3;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new uta());
                    return;
                }
                return;
        }
    }
}
