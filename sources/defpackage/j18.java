package defpackage;

import android.content.Context;
public final class j18 implements zmc {
    public final byte a;
    public final Context b;
    public final int c;
    public final ayb d;
    public final v08 e;
    public final Boolean f;

    public j18(Context context, int i, ayb aybVar, v08 v08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = aybVar;
        this.e = v08Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        v08 v08Var = this.e;
        switch (b) {
            case 0:
                m41 j = v08Var.j();
                w18.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                m41 j2 = v08Var.j();
                w18.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                m41 j3 = v08Var.j();
                w18.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                m41 j4 = v08Var.j();
                w18.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
