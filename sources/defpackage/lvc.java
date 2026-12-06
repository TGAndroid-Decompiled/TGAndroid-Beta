package defpackage;

import java.util.Locale;
public final class lvc implements Runnable {
    public final byte a;
    public final svc b;

    public lvc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                if (svcVar.c == 2) {
                    if (svcVar.y == 0) {
                        if4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(svcVar.y);
                    sb.append(" in=");
                    sb.append(svcVar.w);
                    sb.append("B out=");
                    sb.append(svcVar.x);
                    sb.append("B (ratio ");
                    if (svcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(svcVar.w / svcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = svcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    to9.s(str2, sb);
                    return;
                }
                return;
            case 1:
                if (svcVar.c == 2) {
                    svcVar.u();
                    return;
                }
                return;
            case 2:
                svcVar.t();
                gw1 gw1Var = svcVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new jwa());
                    return;
                }
                return;
            default:
                if (svcVar.c != 4) {
                    z = false;
                }
                svcVar.k("field send preview", false);
                kvc kvcVar = svcVar.L;
                if (kvcVar != null) {
                    bnc bncVar = new bnc(svcVar, kvcVar, (byte) 20);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    ul.f3(bncVar, j);
                    return;
                }
                return;
        }
    }
}
