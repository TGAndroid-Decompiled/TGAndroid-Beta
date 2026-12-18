package defpackage;

import android.content.Context;
public final class a52 extends ngd {
    public final byte x;
    public final an9 y;

    public a52(i01 i01Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = i01Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        an9 an9Var = this.y;
        switch (b) {
            case 0:
                lx2 lx2Var = ((b52) ((i01) an9Var).f).R;
                if (lx2Var != null) {
                    lx2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((nhd) an9Var).d.N0(this, obj, i);
                return;
            default:
                ((ohd) an9Var).I.presentFragment(new f9c(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((nhd) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public a52(an9 an9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = an9Var;
    }
}
