package defpackage;

import android.content.Context;
import android.net.Uri;
public final class j93 implements wk0 {
    public static final ilb d = i6f.a(new j50((byte) 1));
    public final fl7 a;
    public final o17 b;
    public final int c;

    public j93(md mdVar) {
        this.b = new o17((Context) mdVar.c, (byte) 20);
        fl7 fl7Var = (fl7) d.get();
        fl7Var.getClass();
        this.a = fl7Var;
        this.c = mdVar.b;
    }

    @Override
    public final wb6 F(lx6 lx6Var) {
        byte[] bArr = lx6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = lx6Var.n;
        if (uri != null) {
            return this.a.a(new i93(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final wb6 O(byte[] bArr) {
        return this.a.a(new i93(this, bArr, (byte) 0));
    }
}
