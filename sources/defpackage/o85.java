package defpackage;

import android.content.Context;
import android.view.View;
public final class o85 extends ndb {
    public final byte F3 = 0;
    public final j11 G3;

    public o85(b95 b95Var, Context context, int i, long j, z6c z6cVar) {
        super(context, i, j, z6cVar, null);
        this.G3 = b95Var;
    }

    @Override
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((ndb) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override
    public final b61 j() {
        switch (this.F3) {
            case 0:
                b95 b95Var = (b95) this.G3;
                return new b61(b95Var.c, b95Var.K0);
            default:
                return super.j();
        }
    }

    public o85(ndb ndbVar, Context context, int i, long j, z6c z6cVar, View view) {
        super(context, i, j, z6cVar, view);
        this.G3 = ndbVar;
    }
}
