package defpackage;

import java.util.Locale;
public final class cue implements Runnable {
    public final byte a;
    public final lue b;

    public cue(lue lueVar, byte b) {
        this.a = b;
        this.b = lueVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        lue lueVar = this.b;
        switch (b) {
            case 0:
                lueVar.h(true);
                return;
            case 1:
                if (lueVar.c == 2) {
                    if (lueVar.y == 0) {
                        mk4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(lueVar.y);
                    sb.append(" in=");
                    sb.append(lueVar.w);
                    sb.append("B out=");
                    sb.append(lueVar.x);
                    sb.append("B (ratio ");
                    if (lueVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(lueVar.w / lueVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (lueVar.I == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    de9.r(str2, sb);
                    return;
                }
                return;
            case 2:
                if (lueVar.c == 2) {
                    lueVar.x();
                    return;
                }
                return;
            case 3:
                lueVar.v();
                rx1 rx1Var = lueVar.b.a.H3;
                if (rx1Var != null) {
                    rx1Var.presentFragment(new z7b());
                    return;
                }
                return;
            default:
                if (lueVar.c != 4) {
                    z = false;
                }
                lueVar.k("field send preview", false);
                bue bueVar = lueVar.R;
                if (bueVar != null) {
                    lse lseVar = new lse(lueVar, bueVar, (byte) 3);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    an.i3(lseVar, j);
                    return;
                }
                return;
        }
    }
}
