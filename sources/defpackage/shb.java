package defpackage;

import android.media.MediaDataSource;
import android.net.Uri;
import java.io.IOException;
public final class shb extends MediaDataSource {
    public final Uri a;
    public final long b;
    public volatile ci4 c;
    public long d = -1;
    public volatile boolean e;

    public shb(long j, Uri uri) {
        this.a = uri;
        this.b = j;
    }

    @Override
    public final void close() {
        this.e = true;
        ci4 ci4Var = this.c;
        if (ci4Var != null) {
            try {
                ci4Var.close();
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
                ci4 ci4Var = this.c;
                this.c = null;
                if (ci4Var != null) {
                    ci4Var.close();
                }
                ci4 ci4Var2 = new ci4();
                ci4Var2.open(new o93(j, this.a));
                this.c = ci4Var2;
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
