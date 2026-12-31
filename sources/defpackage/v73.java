package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
public final class v73 implements ol0 {
    public static final nib e = cbi.a(new j60((byte) 1));
    public final nk7 a;
    public final e17 b;
    public final BitmapFactory.Options c;
    public final int d;

    public v73(nti ntiVar) {
        this.b = new e17((Context) ntiVar.b, (byte) 25);
        nk7 nk7Var = (nk7) ntiVar.c;
        if (nk7Var == null) {
            nk7Var = (nk7) e.get();
            nk7Var.getClass();
        }
        this.a = nk7Var;
        this.c = (BitmapFactory.Options) ntiVar.d;
        this.d = ntiVar.a;
    }

    @Override
    public final ib6 J(ex6 ex6Var) {
        byte[] bArr = ex6Var.k;
        if (bArr != null) {
            return K(bArr);
        }
        Uri uri = ex6Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    @Override
    public final ib6 K(byte[] bArr) {
        return this.a.a(new u73(this, bArr, (byte) 0));
    }

    public final ib6 a(Uri uri) {
        return this.a.a(new u73(this, uri, (byte) 1));
    }
}
