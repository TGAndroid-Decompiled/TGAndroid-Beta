package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class udb implements x93 {
    public final x93 a;
    public long b;
    public Uri c;
    public Map d;

    public udb(x93 x93Var) {
        x93Var.getClass();
        this.a = x93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(ufc ufcVar) {
        ufcVar.getClass();
        this.a.addTransferListener(ufcVar);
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
    public final long open(da3 da3Var) {
        x93 x93Var = this.a;
        this.c = da3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return x93Var.open(da3Var);
        } finally {
            Uri uri = x93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = x93Var.getResponseHeaders();
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
