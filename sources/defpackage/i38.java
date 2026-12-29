package defpackage;

import android.content.Context;
public final class i38 implements ubf {
    public final byte a;
    public final Context b;
    public final int c;
    public final ule d;
    public final u28 e;
    public final Boolean f;

    public i38(Context context, int i, ule uleVar, u28 u28Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = uleVar;
        this.e = u28Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u28 u28Var = this.e;
        switch (b) {
            case 0:
                v41 i = u28Var.i();
                v38.v(this.b, this.c, this.d, i, (String) obj, this.f);
                return;
            case 1:
                v41 i2 = u28Var.i();
                v38.v(this.b, this.c, this.d, i2, (String) obj, this.f);
                return;
            case 2:
                v41 i3 = u28Var.i();
                v38.v(this.b, this.c, this.d, i3, (String) obj, this.f);
                return;
            default:
                v41 i4 = u28Var.i();
                v38.v(this.b, this.c, this.d, i4, (String) obj, this.f);
                return;
        }
    }
}
