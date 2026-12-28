package defpackage;

import android.content.Context;
public final class q18 implements d8f {
    public final byte a;
    public final Context b;
    public final int c;
    public final wie d;
    public final c18 e;
    public final Boolean f;

    public q18(Context context, int i, wie wieVar, c18 c18Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wieVar;
        this.e = c18Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        c18 c18Var = this.e;
        switch (b) {
            case 0:
                u41 i = c18Var.i();
                d28.v(this.b, this.c, this.d, i, (String) obj, this.f);
                return;
            case 1:
                u41 i2 = c18Var.i();
                d28.v(this.b, this.c, this.d, i2, (String) obj, this.f);
                return;
            case 2:
                u41 i3 = c18Var.i();
                d28.v(this.b, this.c, this.d, i3, (String) obj, this.f);
                return;
            default:
                u41 i4 = c18Var.i();
                d28.v(this.b, this.c, this.d, i4, (String) obj, this.f);
                return;
        }
    }
}
