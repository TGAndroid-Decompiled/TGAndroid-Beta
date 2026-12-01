package defpackage;

import android.util.Log;
import java.util.Locale;
public final class usc implements Runnable {
    public final byte a;
    public final btc b;

    public usc(btc btcVar, byte b) {
        this.a = b;
        this.b = btcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        byte b = this.a;
        btc btcVar = this.b;
        switch (b) {
            case 0:
                if (btcVar.c == 2) {
                    if (btcVar.y == 0) {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                    sb.append(btcVar.y);
                    sb.append(" in=");
                    sb.append(btcVar.w);
                    sb.append("B out=");
                    sb.append(btcVar.x);
                    sb.append("B (ratio ");
                    if (btcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(btcVar.w / btcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = btcVar.F;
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
                btcVar.n("field send preview");
                return;
            case 2:
                if (btcVar.c == 2) {
                    btcVar.v();
                    return;
                }
                return;
            default:
                btcVar.u();
                ov1 ov1Var = btcVar.b.a.E3;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new vta());
                    return;
                }
                return;
        }
    }
}
