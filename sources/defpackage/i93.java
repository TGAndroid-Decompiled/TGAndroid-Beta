package defpackage;

import android.content.Context;
import android.net.Uri;
public final class i93 implements vk0 {
    public static final ilb d = j6f.a(new i50((byte) 1));
    public final fl7 a;
    public final n17 b;
    public final int c;

    public i93(ld ldVar) {
        this.b = new n17((Context) ldVar.c, (byte) 20);
        fl7 fl7Var = (fl7) d.get();
        fl7Var.getClass();
        this.a = fl7Var;
        this.c = ldVar.b;
    }

    @Override
    public final vb6 F(kx6 kx6Var) {
        byte[] bArr = kx6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = kx6Var.n;
        if (uri != null) {
            return this.a.a(new h93(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final vb6 O(byte[] bArr) {
        return this.a.a(new h93(this, bArr, (byte) 0));
    }
}
