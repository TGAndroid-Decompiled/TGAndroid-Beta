package defpackage;

import android.media.MediaDataSource;
import android.net.Uri;
import java.io.IOException;
public final class fab extends MediaDataSource {
    public final Uri a;
    public final long b;
    public volatile de4 c;
    public long d = -1;
    public volatile boolean e;

    public fab(long j, Uri uri) {
        this.a = uri;
        this.b = j;
    }

    @Override
    public final void close() {
        this.e = true;
        de4 de4Var = this.c;
        if (de4Var != null) {
            try {
                de4Var.close();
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
                de4 de4Var = this.c;
                this.c = null;
                if (de4Var != null) {
                    de4Var.close();
                }
                de4 de4Var2 = new de4();
                de4Var2.open(new w73(j, this.a));
                this.c = de4Var2;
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
