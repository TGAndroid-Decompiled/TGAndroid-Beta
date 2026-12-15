package defpackage;

import android.media.AudioTrack;
public final class k50 {
    public final j50 a;
    public final int b;
    public final pv2 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public k50(AudioTrack audioTrack, pv2 pv2Var) {
        this.a = new j50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = pv2Var;
        a(0);
    }

    public final void a(int i) {
        this.d = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        this.f = 500000;
                        return;
                    } else {
                        vrb.a();
                        return;
                    }
                }
                this.f = 10000000;
                return;
            }
            this.f = 10000;
            return;
        }
        this.g = 0L;
        this.h = -1L;
        this.i = -9223372036854775807L;
        this.e = System.nanoTime() / 1000;
        this.f = 10000;
    }
}
