package defpackage;

import java.util.Locale;
public final class otc implements Runnable {
    public final byte a;
    public final vtc b;

    public otc(vtc vtcVar, byte b) {
        this.a = b;
        this.b = vtcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        vtc vtcVar = this.b;
        switch (b) {
            case 0:
                if (vtcVar.c == 2) {
                    if (vtcVar.y == 0) {
                        ue4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(vtcVar.y);
                    sb.append(" in=");
                    sb.append(vtcVar.w);
                    sb.append("B out=");
                    sb.append(vtcVar.x);
                    sb.append("B (ratio ");
                    if (vtcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(vtcVar.w / vtcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = vtcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    cn9.s(str2, sb);
                    return;
                }
                return;
            case 1:
                if (vtcVar.c == 2) {
                    vtcVar.u();
                    return;
                }
                return;
            case 2:
                vtcVar.t();
                bw1 bw1Var = vtcVar.b.a.E3;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new nua());
                    return;
                }
                return;
            default:
                if (vtcVar.c != 4) {
                    z = false;
                }
                vtcVar.k("field send preview", false);
                ntc ntcVar = vtcVar.L;
                if (ntcVar != null) {
                    imc imcVar = new imc(vtcVar, ntcVar, (byte) 9);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    ol.e3(imcVar, j);
                    return;
                }
                return;
        }
    }
}
