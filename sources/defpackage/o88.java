package defpackage;

import android.content.Context;
public final class o88 implements cxc {
    public final byte a;
    public final Context b;
    public final int c;
    public final z6c d;
    public final a88 e;
    public final Boolean f;

    public o88(Context context, int i, z6c z6cVar, a88 a88Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = z6cVar;
        this.e = a88Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        a88 a88Var = this.e;
        switch (b) {
            case 0:
                b61 j = a88Var.j();
                b98.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                b61 j2 = a88Var.j();
                b98.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                b61 j3 = a88Var.j();
                b98.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                b61 j4 = a88Var.j();
                b98.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
