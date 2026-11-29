package defpackage;

import android.content.Context;
import android.net.Uri;
public final class r83 implements xk0 {
    public static final mib d = z2f.a(new l50((byte) 1));
    public final ej7 a;
    public final nz6 b;
    public final int c;

    public r83(ee eeVar) {
        this.b = new nz6((Context) eeVar.c, (byte) 20);
        ej7 ej7Var = (ej7) d.get();
        ej7Var.getClass();
        this.a = ej7Var;
        this.c = eeVar.b;
    }

    @Override
    public final v96 G(lv6 lv6Var) {
        byte[] bArr = lv6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = lv6Var.n;
        if (uri != null) {
            return this.a.a(new q83(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final v96 O(byte[] bArr) {
        return this.a.a(new q83(this, bArr, (byte) 0));
    }
}
