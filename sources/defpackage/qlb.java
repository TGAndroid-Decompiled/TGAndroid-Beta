package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public final class qlb implements mc3 {
    public final mc3 a;
    public long b;
    public Uri c;
    public Map d;

    public qlb(mc3 mc3Var) {
        mc3Var.getClass();
        this.a = mc3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        this.a.addTransferListener(sncVar);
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
    public final long open(sc3 sc3Var) {
        mc3 mc3Var = this.a;
        this.c = sc3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return mc3Var.open(sc3Var);
        } finally {
            Uri uri = mc3Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = mc3Var.getResponseHeaders();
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
