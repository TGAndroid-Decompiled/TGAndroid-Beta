package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
public final class oc3 implements tm0 {
    public static final vzb e = eof.a(new f70((byte) 1));
    public final vu7 a;
    public final ab7 b;
    public final BitmapFactory.Options c;
    public final int d;

    public oc3(u8g u8gVar) {
        this.b = new ab7((Context) u8gVar.b, (byte) 20);
        vu7 vu7Var = (vu7) u8gVar.c;
        if (vu7Var == null) {
            vu7Var = (vu7) e.get();
            vu7Var.getClass();
        }
        this.a = vu7Var;
        this.c = (BitmapFactory.Options) u8gVar.d;
        this.d = u8gVar.a;
    }

    @Override
    public final dl6 J(a77 a77Var) {
        byte[] bArr = a77Var.k;
        if (bArr != null) {
            return Z(bArr);
        }
        Uri uri = a77Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    @Override
    public final dl6 Z(byte[] bArr) {
        return this.a.a(new nc3(this, bArr, (byte) 0));
    }

    public final dl6 a(Uri uri) {
        return this.a.a(new nc3(this, uri, (byte) 1));
    }
}
