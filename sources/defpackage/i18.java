package defpackage;

import android.content.Context;
public final class i18 implements xmc {
    public final byte a;
    public final Context b;
    public final int c;
    public final yxb d;
    public final u08 e;
    public final Boolean f;

    public i18(Context context, int i, yxb yxbVar, u08 u08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = yxbVar;
        this.e = u08Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u08 u08Var = this.e;
        switch (b) {
            case 0:
                m41 j = u08Var.j();
                v18.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                m41 j2 = u08Var.j();
                v18.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                m41 j3 = u08Var.j();
                v18.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                m41 j4 = u08Var.j();
                v18.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
