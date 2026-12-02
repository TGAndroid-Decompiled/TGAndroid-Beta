package defpackage;

import android.content.Context;
import android.view.View;
public final class v05 extends q0b {
    public final byte u3 = 0;
    public final lz0 v3;

    public v05(h15 h15Var, Context context, int i, long j, stb stbVar) {
        super(context, i, j, stbVar, null);
        this.v3 = h15Var;
    }

    @Override
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((q0b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final b41 j() {
        switch (this.u3) {
            case 0:
                h15 h15Var = (h15) this.v3;
                return new b41(h15Var.c, h15Var.H0);
            default:
                return super.j();
        }
    }

    public v05(q0b q0bVar, Context context, int i, long j, stb stbVar, View view) {
        super(context, i, j, stbVar, view);
        this.v3 = q0bVar;
    }
}
