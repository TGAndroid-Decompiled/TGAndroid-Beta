package defpackage;

import java.util.Locale;
public final class evc implements Runnable {
    public final byte a;
    public final lvc b;

    public evc(lvc lvcVar, byte b) {
        this.a = b;
        this.b = lvcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        lvc lvcVar = this.b;
        switch (b) {
            case 0:
                if (lvcVar.c == 2) {
                    if (lvcVar.y == 0) {
                        ef4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(lvcVar.y);
                    sb.append(" in=");
                    sb.append(lvcVar.w);
                    sb.append("B out=");
                    sb.append(lvcVar.x);
                    sb.append("B (ratio ");
                    if (lvcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(lvcVar.w / lvcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = lvcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    io9.r(str2, sb);
                    return;
                }
                return;
            case 1:
                if (lvcVar.c == 2) {
                    lvcVar.u();
                    return;
                }
                return;
            case 2:
                lvcVar.t();
                bw1 bw1Var = lvcVar.b.a.E3;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new bwa());
                    return;
                }
                return;
            default:
                if (lvcVar.c != 4) {
                    z = false;
                }
                lvcVar.i("field send preview", false);
                dvc dvcVar = lvcVar.L;
                if (dvcVar != null) {
                    umc umcVar = new umc(lvcVar, dvcVar, (byte) 20);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    pl.f3(umcVar, j);
                    return;
                }
                return;
        }
    }
}
