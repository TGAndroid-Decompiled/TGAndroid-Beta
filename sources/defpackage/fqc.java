package defpackage;

import android.util.Log;
import java.util.Locale;
public final class fqc implements Runnable {
    public final byte a;
    public final mqc b;

    public fqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                if (mqcVar.c == 2) {
                    if (mqcVar.y == 0) {
                        Log.w("VoiceLive", "SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("self-check ok: chunks=");
                    sb.append(mqcVar.y);
                    sb.append(" in=");
                    sb.append(mqcVar.w);
                    sb.append("B out=");
                    sb.append(mqcVar.x);
                    sb.append("B (ratio ");
                    if (mqcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(mqcVar.w / mqcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = mqcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    ks2.x(sb, str2, "VoiceLive");
                    return;
                }
                return;
            case 1:
                mqcVar.n("field send preview");
                return;
            case 2:
                if (mqcVar.c == 2) {
                    mqcVar.v();
                    return;
                }
                return;
            default:
                mqcVar.u();
                cv1 cv1Var = mqcVar.b.a.E3;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new ira());
                    return;
                }
                return;
        }
    }
}
