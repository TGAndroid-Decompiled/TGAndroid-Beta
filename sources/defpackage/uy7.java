package defpackage;

import android.content.Context;
public final class uy7 implements fkc {
    public final byte a;
    public final Context b;
    public final int c;
    public final hvb d;
    public final ty7 e;

    public uy7(Context context, int i, hvb hvbVar, ty7 ty7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = hvbVar;
        this.e = ty7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ty7 ty7Var = this.e;
        switch (b) {
            case 0:
                c41 j = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                c41 j2 = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
