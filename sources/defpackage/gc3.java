package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
public final class gc3 implements qm0 {
    public static final ozb e = q7h.a(new d70((byte) 1));
    public final ru7 a;
    public final sa7 b;
    public final BitmapFactory.Options c;
    public final int d;

    public gc3(bsh bshVar) {
        this.b = new sa7((Context) bshVar.b, (byte) 20);
        ru7 ru7Var = (ru7) bshVar.c;
        if (ru7Var == null) {
            ru7Var = (ru7) e.get();
            ru7Var.getClass();
        }
        this.a = ru7Var;
        this.c = (BitmapFactory.Options) bshVar.d;
        this.d = bshVar.a;
    }

    @Override
    public final xk6 M(t67 t67Var) {
        byte[] bArr = t67Var.k;
        if (bArr != null) {
            return S(bArr);
        }
        Uri uri = t67Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    @Override
    public final xk6 S(byte[] bArr) {
        return this.a.a(new fc3(this, bArr, (byte) 0));
    }

    public final xk6 a(Uri uri) {
        return this.a.a(new fc3(this, uri, (byte) 1));
    }
}
