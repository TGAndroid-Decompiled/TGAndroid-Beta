package defpackage;

import android.content.Context;
public final class h08 implements xkc {
    public final byte a;
    public final Context b;
    public final int c;
    public final ewb d;
    public final sz7 e;
    public final Boolean f;

    public h08(Context context, int i, ewb ewbVar, sz7 sz7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = ewbVar;
        this.e = sz7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sz7 sz7Var = this.e;
        switch (b) {
            case 0:
                m41 j = sz7Var.j();
                q08.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                m41 j2 = sz7Var.j();
                q08.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                m41 j3 = sz7Var.j();
                q08.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                m41 j4 = sz7Var.j();
                q08.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
