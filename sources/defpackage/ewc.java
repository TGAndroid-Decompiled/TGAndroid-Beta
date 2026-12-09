package defpackage;

import java.util.Locale;
public final class ewc implements Runnable {
    public final byte a;
    public final mwc b;

    public ewc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                if (mwcVar.c == 2) {
                    if (mwcVar.y == 0) {
                        mf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(mwcVar.y);
                    sb.append(" in=");
                    sb.append(mwcVar.w);
                    sb.append("B out=");
                    sb.append(mwcVar.x);
                    sb.append("B (ratio ");
                    if (mwcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(mwcVar.w / mwcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    byte b2 = mwcVar.F;
                    if (b2 == 1) {
                        str2 = "MediaController";
                    } else if (b2 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    op9.s(str2, sb);
                    return;
                }
                return;
            case 1:
                if (mwcVar.c == 2) {
                    mwcVar.u();
                    return;
                }
                return;
            case 2:
                mwcVar.t();
                kw1 kw1Var = mwcVar.b.a.E3;
                if (kw1Var != null) {
                    kw1Var.presentFragment(new fxa());
                    return;
                }
                return;
            default:
                if (mwcVar.c != 4) {
                    z = false;
                }
                mwcVar.k("field send preview", false);
                dwc dwcVar = mwcVar.L;
                if (dwcVar != null) {
                    gwc gwcVar = new gwc(mwcVar, dwcVar, (byte) 0);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    bm.g3(gwcVar, j);
                    return;
                }
                return;
        }
    }
}
