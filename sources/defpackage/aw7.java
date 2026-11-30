package defpackage;

import android.content.Context;
public final class aw7 implements ngc {
    public final byte a;
    public final Context b;
    public final int c;
    public final trb d;
    public final pv7 e;
    public final Boolean f;

    public aw7(Context context, int i, trb trbVar, pv7 pv7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = trbVar;
        this.e = pv7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pv7 pv7Var = this.e;
        switch (b) {
            case 0:
                e31 j = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                e31 j2 = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                e31 j3 = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                e31 j4 = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
