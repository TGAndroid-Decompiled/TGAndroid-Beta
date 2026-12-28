package defpackage;

import android.content.Context;
public final class cge extends kd6 {
    public final byte P;
    public final dge Q;

    public cge(dge dgeVar, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.P = b;
        this.Q = dgeVar;
    }

    @Override
    public final int c() {
        byte b = this.P;
        dge dgeVar = this.Q;
        switch (b) {
            case 0:
                return dgeVar.a(super.c());
            default:
                return dgeVar.a(super.c());
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.P;
        dge dgeVar = this.Q;
        switch (b) {
            case 0:
                return dgeVar.a(i);
            default:
                return dgeVar.a(i);
        }
    }
}
