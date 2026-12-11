package defpackage;

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;
public final class pnc implements o93 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public pnc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override
    public final void addTransferListener(bbc bbcVar) {
        this.a.addTransferListener(bbcVar);
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override
    public final long open(u93 u93Var) {
        t93 a = u93Var.a();
        a.e = u93Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
