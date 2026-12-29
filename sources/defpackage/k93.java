package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
public final class k93 implements ul0 {
    public static final ypb e = t2i.a(new o60((byte) 1));
    public final to7 a;
    public final gj2 b;
    public final BitmapFactory.Options c;
    public final int d;

    public k93(cmi cmiVar) {
        this.b = new gj2((Context) cmiVar.b, (byte) 24);
        to7 to7Var = (to7) cmiVar.c;
        if (to7Var == null) {
            to7Var = (to7) e.get();
            to7Var.getClass();
        }
        this.a = to7Var;
        this.c = (BitmapFactory.Options) cmiVar.d;
        this.d = cmiVar.a;
    }

    @Override
    public final we6 D0(byte[] bArr) {
        return this.a.a(new j93(this, bArr, (byte) 0));
    }

    @Override
    public final we6 Z(c17 c17Var) {
        byte[] bArr = c17Var.k;
        if (bArr != null) {
            return D0(bArr);
        }
        Uri uri = c17Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    public final we6 a(Uri uri) {
        return this.a.a(new j93(this, uri, (byte) 1));
    }
}
