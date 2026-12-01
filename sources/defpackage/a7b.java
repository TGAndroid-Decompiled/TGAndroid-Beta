package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class a7b implements n83 {
    public final n83 a;
    public long b;
    public Uri c;
    public Map d;

    public a7b(n83 n83Var) {
        n83Var.getClass();
        this.a = n83Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(y7c y7cVar) {
        y7cVar.getClass();
        this.a.addTransferListener(y7cVar);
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
    public final long open(t83 t83Var) {
        n83 n83Var = this.a;
        this.c = t83Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return n83Var.open(t83Var);
        } finally {
            Uri uri = n83Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = n83Var.getResponseHeaders();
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
