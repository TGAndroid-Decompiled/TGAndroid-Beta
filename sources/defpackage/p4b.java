package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class p4b implements q73 {
    public final q73 a;
    public long b;
    public Uri c;
    public Map d;

    public p4b(q73 q73Var) {
        q73Var.getClass();
        this.a = q73Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(m5c m5cVar) {
        m5cVar.getClass();
        this.a.addTransferListener(m5cVar);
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
    public final long open(w73 w73Var) {
        q73 q73Var = this.a;
        this.c = w73Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return q73Var.open(w73Var);
        } finally {
            Uri uri = q73Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = q73Var.getResponseHeaders();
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
