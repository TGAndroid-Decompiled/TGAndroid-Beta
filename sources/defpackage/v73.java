package defpackage;

import android.content.Context;
import android.net.Uri;
public final class v73 implements xj0 {
    public static final jjb d = g4f.a(new l40((byte) 1));
    public final lj7 a;
    public final uh2 b;
    public final int c;

    public v73(ed edVar) {
        this.b = new uh2((Context) edVar.c);
        lj7 lj7Var = (lj7) d.get();
        lj7Var.getClass();
        this.a = lj7Var;
        this.c = edVar.b;
    }

    @Override
    public final da6 I(tv6 tv6Var) {
        byte[] bArr = tv6Var.k;
        if (bArr != null) {
            return R(bArr);
        }
        Uri uri = tv6Var.n;
        if (uri != null) {
            return this.a.a(new u73(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final da6 R(byte[] bArr) {
        return this.a.a(new u73(this, bArr, (byte) 0));
    }
}
