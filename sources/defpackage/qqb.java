package defpackage;

import android.media.MediaDataSource;
import android.net.Uri;
import java.io.IOException;
public final class qqb extends MediaDataSource {
    public final Uri a;
    public final long b;
    public volatile zl4 c;
    public long d = -1;
    public volatile boolean e;

    public qqb(long j, Uri uri) {
        this.a = uri;
        this.b = j;
    }

    @Override
    public final void close() {
        this.e = true;
        zl4 zl4Var = this.c;
        if (zl4Var != null) {
            try {
                zl4Var.close();
            } catch (Throwable unused) {
            }
        }
    }

    @Override
    public final long getSize() {
        return this.b;
    }

    @Override
    public final synchronized int readAt(long j, byte[] bArr, int i, int i2) {
        if (!this.e) {
            int i3 = -1;
            if (j >= this.b) {
                return -1;
            }
            if (i2 == 0) {
                return 0;
            }
            if (this.c == null || j != this.d) {
                zl4 zl4Var = this.c;
                this.c = null;
                if (zl4Var != null) {
                    zl4Var.close();
                }
                zl4 zl4Var2 = new zl4();
                zl4Var2.open(new qc3(j, this.a));
                this.c = zl4Var2;
                this.d = j;
            }
            int read = this.c.read(bArr, i, i2);
            if (!this.e) {
                if (read <= 0) {
                    if (read == 0) {
                        i3 = 0;
                    }
                    return i3;
                }
                this.d += read;
                return read;
            }
            throw new IOException("closed");
        }
        throw new IOException("closed");
    }
}
