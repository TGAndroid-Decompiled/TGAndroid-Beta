package defpackage;

import android.content.Context;
import android.net.Uri;
public final class ea3 implements il0 {
    public static final npb d = xaf.a(new u50((byte) 1));
    public final pn7 a;
    public final u37 b;
    public final int c;

    public ea3(qd qdVar) {
        this.b = new u37((Context) qdVar.c, (byte) 19);
        pn7 pn7Var = (pn7) d.get();
        pn7Var.getClass();
        this.a = pn7Var;
        this.c = qdVar.b;
    }

    @Override
    public final ne6 H(sz6 sz6Var) {
        byte[] bArr = sz6Var.k;
        if (bArr != null) {
            return N(bArr);
        }
        Uri uri = sz6Var.n;
        if (uri != null) {
            return this.a.a(new da3(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final ne6 N(byte[] bArr) {
        return this.a.a(new da3(this, bArr, (byte) 0));
    }
}
