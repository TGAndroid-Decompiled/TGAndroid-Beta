package defpackage;

import android.os.SystemClock;
import java.io.InputStream;
public final class pi6 extends InputStream {
    public final InputStream a;
    public final InputStream b;
    public final long[] c;
    public final String d;

    public pi6(InputStream inputStream, long[] jArr, String str) {
        this.b = inputStream;
        this.c = jArr;
        this.d = str;
        this.a = inputStream;
    }

    public final void a(int i) {
        long[] jArr = this.c;
        long j = jArr[0] + i;
        jArr[0] = j;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - qi6.l > 120) {
            qi6.l = elapsedRealtime;
            nm.h3(new oi6((byte) 1, j, this.d));
        }
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final int read() {
        int read = this.a.read();
        if (read >= 0) {
            a(1);
        }
        return read;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read > 0) {
            a(read);
        }
        return read;
    }
}
