package defpackage;

import android.content.Context;
public final class v08 implements xmc {
    public final byte a;
    public final Context b;
    public final int c;
    public final yxb d;
    public final u08 e;

    public v08(Context context, int i, yxb yxbVar, u08 u08Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = yxbVar;
        this.e = u08Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u08 u08Var = this.e;
        switch (b) {
            case 0:
                m41 j = u08Var.j();
                v18.v(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                m41 j2 = u08Var.j();
                v18.v(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
