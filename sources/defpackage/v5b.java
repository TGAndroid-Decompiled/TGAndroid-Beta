package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class v5b implements t73 {
    public final t73 a;
    public long b;
    public Uri c;
    public Map d;

    public v5b(t73 t73Var) {
        t73Var.getClass();
        this.a = t73Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        this.a.addTransferListener(t6cVar);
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
    public final long open(z73 z73Var) {
        t73 t73Var = this.a;
        this.c = z73Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return t73Var.open(z73Var);
        } finally {
            Uri uri = t73Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = t73Var.getResponseHeaders();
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
