package defpackage;

import android.content.Context;
public final class f18 implements qmc {
    public final byte a;
    public final Context b;
    public final int c;
    public final rxb d;
    public final r08 e;
    public final Boolean f;

    public f18(Context context, int i, rxb rxbVar, r08 r08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = rxbVar;
        this.e = r08Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        r08 r08Var = this.e;
        switch (b) {
            case 0:
                m41 j = r08Var.j();
                s18.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                m41 j2 = r08Var.j();
                s18.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                m41 j3 = r08Var.j();
                s18.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                m41 j4 = r08Var.j();
                s18.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
