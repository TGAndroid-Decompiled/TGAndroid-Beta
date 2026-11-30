package defpackage;

import android.content.Context;
public final class su7 implements gfc {
    public final byte a;
    public final Context b;
    public final int c;
    public final kqb d;
    public final hu7 e;
    public final Boolean f;

    public su7(Context context, int i, kqb kqbVar, hu7 hu7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = kqbVar;
        this.e = hu7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hu7 hu7Var = this.e;
        switch (b) {
            case 0:
                e31 j = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                e31 j2 = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                e31 j3 = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                e31 j4 = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
