package defpackage;

import android.content.Context;
import android.net.Uri;
public final class p83 implements ik0 {
    public static final lkb d = g5f.a(new v40((byte) 1));
    public final lk7 a;
    public final t07 b;
    public final int c;

    public p83(dd ddVar) {
        this.b = new t07((Context) ddVar.c, (byte) 20);
        lk7 lk7Var = (lk7) d.get();
        lk7Var.getClass();
        this.a = lk7Var;
        this.c = ddVar.b;
    }

    @Override
    public final bb6 G(qw6 qw6Var) {
        byte[] bArr = qw6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = qw6Var.n;
        if (uri != null) {
            return this.a.a(new o83(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final bb6 O(byte[] bArr) {
        return this.a.a(new o83(this, bArr, (byte) 0));
    }
}
