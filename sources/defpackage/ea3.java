package defpackage;

import android.content.Context;
import android.net.Uri;
public final class ea3 implements il0 {
    public static final tpb d = bbf.a(new u50((byte) 1));
    public final sn7 a;
    public final x37 b;
    public final int c;

    public ea3(qd qdVar) {
        this.b = new x37((Context) qdVar.c, (byte) 19);
        sn7 sn7Var = (sn7) d.get();
        sn7Var.getClass();
        this.a = sn7Var;
        this.c = qdVar.b;
    }

    @Override
    public final qe6 H(vz6 vz6Var) {
        byte[] bArr = vz6Var.k;
        if (bArr != null) {
            return N(bArr);
        }
        Uri uri = vz6Var.n;
        if (uri != null) {
            return this.a.a(new da3(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final qe6 N(byte[] bArr) {
        return this.a.a(new da3(this, bArr, (byte) 0));
    }
}
