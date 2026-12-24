package defpackage;

import android.content.Context;
import android.view.View;
public final class o35 extends o6b {
    public final byte C3 = 0;
    public final sz0 D3;

    public o35(a45 a45Var, Context context, int i, long j, k0c k0cVar) {
        super(context, i, j, k0cVar, null);
        this.D3 = a45Var;
    }

    @Override
    public final int J() {
        switch (this.C3) {
            case 1:
                return ((o6b) this.D3).J();
            default:
                return super.J();
        }
    }

    @Override
    public final j41 j() {
        switch (this.C3) {
            case 0:
                a45 a45Var = (a45) this.D3;
                return new j41(a45Var.c, a45Var.H0);
            default:
                return super.j();
        }
    }

    public o35(o6b o6bVar, Context context, int i, long j, k0c k0cVar, View view) {
        super(context, i, j, k0cVar, view);
        this.D3 = o6bVar;
    }
}
