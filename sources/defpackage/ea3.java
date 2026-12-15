package defpackage;

import android.content.Context;
import android.net.Uri;
public final class ea3 implements il0 {
    public static final rpb d = zaf.a(new u50((byte) 1));
    public final qn7 a;
    public final v37 b;
    public final int c;

    public ea3(qd qdVar) {
        this.b = new v37((Context) qdVar.c, (byte) 19);
        qn7 qn7Var = (qn7) d.get();
        qn7Var.getClass();
        this.a = qn7Var;
        this.c = qdVar.b;
    }

    @Override
    public final oe6 H(tz6 tz6Var) {
        byte[] bArr = tz6Var.k;
        if (bArr != null) {
            return N(bArr);
        }
        Uri uri = tz6Var.n;
        if (uri != null) {
            return this.a.a(new da3(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final oe6 N(byte[] bArr) {
        return this.a.a(new da3(this, bArr, (byte) 0));
    }
}
