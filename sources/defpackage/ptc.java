package defpackage;

import java.util.Locale;
public final class ptc implements Runnable {
    public final byte a;
    public final wtc b;

    public ptc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                if (wtcVar.c == 2) {
                    if (wtcVar.y == 0) {
                        ve4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(wtcVar.y);
                    sb.append(" in=");
                    sb.append(wtcVar.w);
                    sb.append("B out=");
                    sb.append(wtcVar.x);
                    sb.append("B (ratio ");
                    if (wtcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(wtcVar.w / wtcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = wtcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    ep9.r(str2, sb);
                    return;
                }
                return;
            case 1:
                if (wtcVar.c == 2) {
                    wtcVar.u();
                    return;
                }
                return;
            case 2:
                wtcVar.t();
                cw1 cw1Var = wtcVar.b.a.E3;
                if (cw1Var != null) {
                    cw1Var.presentFragment(new oua());
                    return;
                }
                return;
            default:
                if (wtcVar.c != 4) {
                    z = false;
                }
                wtcVar.k("field send preview", false);
                otc otcVar = wtcVar.L;
                if (otcVar != null) {
                    jmc jmcVar = new jmc(wtcVar, otcVar, (byte) 9);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    pl.f3(jmcVar, j);
                    return;
                }
                return;
        }
    }
}
