package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
public final class mc3 implements tm0 {
    public static final oyb e = wmf.a(new f70((byte) 1));
    public final hu7 a;
    public final la7 b;
    public final BitmapFactory.Options c;
    public final int d;

    public mc3(l7g l7gVar) {
        this.b = new la7((Context) l7gVar.b, (byte) 20);
        hu7 hu7Var = (hu7) l7gVar.c;
        if (hu7Var == null) {
            hu7Var = (hu7) e.get();
            hu7Var.getClass();
        }
        this.a = hu7Var;
        this.c = (BitmapFactory.Options) l7gVar.d;
        this.d = l7gVar.a;
    }

    @Override
    public final bl6 J(l67 l67Var) {
        byte[] bArr = l67Var.k;
        if (bArr != null) {
            return Y(bArr);
        }
        Uri uri = l67Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    @Override
    public final bl6 Y(byte[] bArr) {
        return this.a.a(new lc3(this, bArr, (byte) 0));
    }

    public final bl6 a(Uri uri) {
        return this.a.a(new lc3(this, uri, (byte) 1));
    }
}
