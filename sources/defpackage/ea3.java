package defpackage;

import android.content.Context;
import android.net.Uri;
public final class ea3 implements il0 {
    public static final gpb d = naf.a(new u50((byte) 1));
    public final mn7 a;
    public final r37 b;
    public final int c;

    public ea3(qd qdVar) {
        this.b = new r37((Context) qdVar.c, (byte) 19);
        mn7 mn7Var = (mn7) d.get();
        mn7Var.getClass();
        this.a = mn7Var;
        this.c = qdVar.b;
    }

    @Override
    public final le6 H(pz6 pz6Var) {
        byte[] bArr = pz6Var.k;
        if (bArr != null) {
            return N(bArr);
        }
        Uri uri = pz6Var.n;
        if (uri != null) {
            return this.a.a(new da3(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final le6 N(byte[] bArr) {
        return this.a.a(new da3(this, bArr, (byte) 0));
    }
}
