package defpackage;

import android.content.Context;
public final class q08 implements glc {
    public final byte a;
    public final Context b;
    public final int c;
    public final iwb d;
    public final f08 e;
    public final Boolean f;

    public q08(Context context, int i, iwb iwbVar, f08 f08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = iwbVar;
        this.e = f08Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f08 f08Var = this.e;
        switch (b) {
            case 0:
                m41 j = f08Var.j();
                b18.u(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                m41 j2 = f08Var.j();
                b18.u(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                m41 j3 = f08Var.j();
                b18.u(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                m41 j4 = f08Var.j();
                b18.u(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
