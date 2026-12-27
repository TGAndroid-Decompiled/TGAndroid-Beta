package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class jlb implements ec3 {
    public final ec3 a;
    public long b;
    public Uri c;
    public Map d;

    public jlb(ec3 ec3Var) {
        ec3Var.getClass();
        this.a = ec3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(w6e w6eVar) {
        w6eVar.getClass();
        this.a.addTransferListener(w6eVar);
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
    public final long open(kc3 kc3Var) {
        ec3 ec3Var = this.a;
        this.c = kc3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return ec3Var.open(kc3Var);
        } finally {
            Uri uri = ec3Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = ec3Var.getResponseHeaders();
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
