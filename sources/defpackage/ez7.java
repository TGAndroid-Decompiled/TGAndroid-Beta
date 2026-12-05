package defpackage;

import android.content.Context;
public final class ez7 implements fkc {
    public final byte a;
    public final Context b;
    public final int c;
    public final hvb d;
    public final ty7 e;
    public final Boolean f;

    public ez7(Context context, int i, hvb hvbVar, ty7 ty7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = hvbVar;
        this.e = ty7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ty7 ty7Var = this.e;
        switch (b) {
            case 0:
                c41 j = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                c41 j2 = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                c41 j3 = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                c41 j4 = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
