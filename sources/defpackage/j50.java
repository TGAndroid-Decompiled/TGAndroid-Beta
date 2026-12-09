package defpackage;

import android.media.AudioTrack;
public final class j50 {
    public final i50 a;
    public final int b;
    public final a55 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public j50(AudioTrack audioTrack, a55 a55Var) {
        this.a = new i50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = a55Var;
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
                        bqb.b();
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
