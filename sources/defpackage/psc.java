package defpackage;

import android.util.Log;
import java.util.Locale;
public final class psc implements Runnable {
    public final byte a;
    public final wsc b;

    public psc(wsc wscVar, byte b) {
        this.a = b;
        this.b = wscVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        byte b = this.a;
        wsc wscVar = this.b;
        switch (b) {
            case 0:
                if (wscVar.c == 2) {
                    if (wscVar.y == 0) {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                    sb.append(wscVar.y);
                    sb.append(" in=");
                    sb.append(wscVar.w);
                    sb.append("B out=");
                    sb.append(wscVar.x);
                    sb.append("B (ratio ");
                    if (wscVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(wscVar.w / wscVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = wscVar.F;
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
                wscVar.n("field send preview");
                return;
            case 2:
                if (wscVar.c == 2) {
                    wscVar.v();
                    return;
                }
                return;
            default:
                wscVar.u();
                ov1 ov1Var = wscVar.b.a.E3;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new rta());
                    return;
                }
                return;
        }
    }
}
