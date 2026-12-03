package defpackage;

import android.content.Context;
public final class hu1 extends cr0 {
    public final lu1 M;

    public hu1(lu1 lu1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.M = lu1Var;
    }

    @Override
    public final int getSideMenuWidth() {
        cw1 cw1Var = this.M.R;
        int i = cw1.Hd;
        return cw1Var.n7();
    }
}
