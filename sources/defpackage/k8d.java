package defpackage;

import java.util.Locale;
public final class k8d implements Runnable {
    public final byte a;
    public final s8d b;

    public k8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                s8dVar.h(true);
                return;
            case 1:
                if (s8dVar.c == 2) {
                    if (s8dVar.y == 0) {
                        pj4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(s8dVar.y);
                    sb.append(" in=");
                    sb.append(s8dVar.w);
                    sb.append("B out=");
                    sb.append(s8dVar.x);
                    sb.append("B (ratio ");
                    if (s8dVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(s8dVar.w / s8dVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (s8dVar.I == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    le9.s(str2, sb);
                    return;
                }
                return;
            case 2:
                if (s8dVar.c == 2) {
                    s8dVar.x();
                    return;
                }
                return;
            case 3:
                s8dVar.v();
                zw1 zw1Var = s8dVar.b.a.H3;
                if (zw1Var != null) {
                    zw1Var.presentFragment(new k6b());
                    return;
                }
                return;
            default:
                if (s8dVar.c != 4) {
                    z = false;
                }
                s8dVar.j("field send preview", false);
                j8d j8dVar = s8dVar.R;
                if (j8dVar != null) {
                    gyc gycVar = new gyc(s8dVar, j8dVar, (byte) 23);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    cm.g3(gycVar, j);
                    return;
                }
                return;
        }
    }
}
