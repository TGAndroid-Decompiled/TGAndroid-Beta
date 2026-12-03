package defpackage;

import android.content.Context;
public final class ux7 implements pic {
    public final byte a;
    public final Context b;
    public final int c;
    public final rtb d;
    public final jx7 e;
    public final Boolean f;

    public ux7(Context context, int i, rtb rtbVar, jx7 jx7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = rtbVar;
        this.e = jx7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jx7 jx7Var = this.e;
        switch (b) {
            case 0:
                b41 j = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                b41 j2 = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                b41 j3 = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                b41 j4 = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
