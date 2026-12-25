package defpackage;

import java.util.Locale;
public final class k9d implements Runnable {
    public final byte a;
    public final u9d b;

    public k9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        boolean z;
        long j;
        byte b = this.a;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                u9dVar.h(true);
                return;
            case 1:
                if (u9dVar.c == 2) {
                    if (u9dVar.y == 0) {
                        rk4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(u9dVar.y);
                    sb.append(" in=");
                    sb.append(u9dVar.w);
                    sb.append("B out=");
                    sb.append(u9dVar.x);
                    sb.append("B (ratio ");
                    if (u9dVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(u9dVar.w / u9dVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (u9dVar.I == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    hd9.r(str2, sb);
                    return;
                }
                return;
            case 2:
                if (u9dVar.c == 2) {
                    u9dVar.x();
                    return;
                }
                return;
            case 3:
                u9dVar.v();
                wx1 wx1Var = u9dVar.b.a.H3;
                if (wx1Var != null) {
                    wx1Var.presentFragment(new h7b());
                    return;
                }
                return;
            default:
                if (u9dVar.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                u9dVar.j("field send preview", false);
                j9d j9dVar = u9dVar.R;
                if (j9dVar != null) {
                    l9d l9dVar = new l9d(u9dVar, j9dVar, (byte) 1);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    cn.h3(l9dVar, j);
                    return;
                }
                return;
        }
    }
}
