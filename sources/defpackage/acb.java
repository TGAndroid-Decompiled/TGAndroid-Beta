package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class acb implements ca3 {
    public final ca3 a;
    public long b;
    public Uri c;
    public Map d;

    public acb(ca3 ca3Var) {
        ca3Var.getClass();
        this.a = ca3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(fdc fdcVar) {
        fdcVar.getClass();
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
        ca3 ca3Var = this.a;
        this.c = ia3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return ca3Var.open(ia3Var);
        } finally {
            Uri uri = ca3Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = ca3Var.getResponseHeaders();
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
