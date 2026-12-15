package defpackage;

import android.content.Context;
public final class l18 implements cnc {
    public final byte a;
    public final Context b;
    public final int c;
    public final cyb d;
    public final x08 e;
    public final Boolean f;

    public l18(Context context, int i, cyb cybVar, x08 x08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = cybVar;
        this.e = x08Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x08 x08Var = this.e;
        switch (b) {
            case 0:
                m41 j = x08Var.j();
                y18.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                m41 j2 = x08Var.j();
                y18.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                m41 j3 = x08Var.j();
                y18.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                m41 j4 = x08Var.j();
                y18.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
