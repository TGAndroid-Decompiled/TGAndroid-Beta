package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class mab implements q93 {
    public final q93 a;
    public long b;
    public Uri c;
    public Map d;

    public mab(q93 q93Var) {
        q93Var.getClass();
        this.a = q93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        this.a.addTransferListener(hbcVar);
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
    public final long open(w93 w93Var) {
        q93 q93Var = this.a;
        this.c = w93Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return q93Var.open(w93Var);
        } finally {
            Uri uri = q93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = q93Var.getResponseHeaders();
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
