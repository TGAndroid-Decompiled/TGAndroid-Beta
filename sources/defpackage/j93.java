package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
public final class j93 implements ul0 {
    public static final qnb e = czh.a(new o60((byte) 1));
    public final on7 a;
    public final fj2 b;
    public final BitmapFactory.Options c;
    public final int d;

    public j93(iii iiiVar) {
        this.b = new fj2((Context) iiiVar.b, (byte) 24);
        on7 on7Var = (on7) iiiVar.c;
        if (on7Var == null) {
            on7Var = (on7) e.get();
            on7Var.getClass();
        }
        this.a = on7Var;
        this.c = (BitmapFactory.Options) iiiVar.d;
        this.d = iiiVar.a;
    }

    @Override
    public final se6 W(vz6 vz6Var) {
        byte[] bArr = vz6Var.k;
        if (bArr != null) {
            return p0(bArr);
        }
        Uri uri = vz6Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    public final se6 a(Uri uri) {
        return this.a.a(new i93(this, uri, (byte) 1));
    }

    @Override
    public final se6 p0(byte[] bArr) {
        return this.a.a(new i93(this, bArr, (byte) 0));
    }
}
