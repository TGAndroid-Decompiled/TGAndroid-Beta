package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class q9b implements l93 {
    public final l93 a;
    public long b;
    public Uri c;
    public Map d;

    public q9b(l93 l93Var) {
        l93Var.getClass();
        this.a = l93Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(nac nacVar) {
        nacVar.getClass();
        this.a.addTransferListener(nacVar);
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
    public final long open(r93 r93Var) {
        l93 l93Var = this.a;
        this.c = r93Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return l93Var.open(r93Var);
        } finally {
            Uri uri = l93Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = l93Var.getResponseHeaders();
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
