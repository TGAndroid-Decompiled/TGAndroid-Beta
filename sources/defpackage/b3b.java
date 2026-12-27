package defpackage;

import android.media.MediaFormat;
public final class b3b implements zje {
    public final long[] a = new long[8];
    public final long[] b = new long[8];
    public int c;
    public int d;

    @Override
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
        if (j2 == -9223372036854775807L) {
            return;
        }
        synchronized (this) {
            long[] jArr = this.a;
            int i = this.c;
            jArr[i] = j2;
            this.b[i] = j;
            this.c = (i + 1) % 8;
            this.d = Math.min(this.d + 1, 8);
        }
    }
}
