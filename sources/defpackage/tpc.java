package defpackage;

import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSource;
public final class tpc implements ca3 {
    public final ExtendedDefaultDataSource a;
    public final long b;

    public tpc(ExtendedDefaultDataSource extendedDefaultDataSource, long j) {
        this.a = extendedDefaultDataSource;
        this.b = j;
    }

    @Override
    public final void addTransferListener(fdc fdcVar) {
        this.a.addTransferListener(fdcVar);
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
    public final long open(ia3 ia3Var) {
        ha3 a = ia3Var.a();
        a.e = ia3Var.e + this.b;
        return this.a.open(a.a());
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
