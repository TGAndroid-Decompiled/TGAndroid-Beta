package defpackage;

import android.content.Context;
public final class iu7 implements gfc {
    public final byte a;
    public final Context b;
    public final int c;
    public final kqb d;
    public final hu7 e;

    public iu7(Context context, int i, kqb kqbVar, hu7 hu7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = kqbVar;
        this.e = hu7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hu7 hu7Var = this.e;
        switch (b) {
            case 0:
                e31 j = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                e31 j2 = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
