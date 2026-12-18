package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
public final class kb3 implements tl0 {
    public static final sxb e = rlf.a(new f60((byte) 1));
    public final jt7 a;
    public final yk2 b;
    public final BitmapFactory.Options c;
    public final int d;

    public kb3(i6g i6gVar) {
        this.b = new yk2((Context) i6gVar.b, (byte) 21);
        jt7 jt7Var = (jt7) i6gVar.c;
        if (jt7Var == null) {
            jt7Var = (jt7) e.get();
            jt7Var.getClass();
        }
        this.a = jt7Var;
        this.c = (BitmapFactory.Options) i6gVar.d;
        this.d = i6gVar.a;
    }

    @Override
    public final uj6 L(o57 o57Var) {
        byte[] bArr = o57Var.k;
        if (bArr != null) {
            return b0(bArr);
        }
        Uri uri = o57Var.n;
        if (uri != null) {
            return a(uri);
        }
        return null;
    }

    public final uj6 a(Uri uri) {
        return this.a.a(new jb3(this, uri, (byte) 1));
    }

    @Override
    public final uj6 b0(byte[] bArr) {
        return this.a.a(new jb3(this, bArr, (byte) 0));
    }
}
