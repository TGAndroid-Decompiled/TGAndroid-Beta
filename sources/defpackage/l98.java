package defpackage;

import android.content.Context;
public final class l98 implements kyc {
    public final byte a;
    public final Context b;
    public final int c;
    public final h8c d;
    public final x88 e;
    public final Boolean f;

    public l98(Context context, int i, h8c h8cVar, x88 x88Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = h8cVar;
        this.e = x88Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x88 x88Var = this.e;
        switch (b) {
            case 0:
                d61 j = x88Var.j();
                z98.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                d61 j2 = x88Var.j();
                z98.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                d61 j3 = x88Var.j();
                z98.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                d61 j4 = x88Var.j();
                z98.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
