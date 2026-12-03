package defpackage;

import android.content.Context;
public final class u32 extends q1d {
    public final byte x;
    public final lc9 y;

    public u32(kz0 kz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = kz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        lc9 lc9Var = this.y;
        switch (b) {
            case 0:
                mv2 mv2Var = ((v32) ((kz0) lc9Var).f).O;
                if (mv2Var != null) {
                    mv2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((q2d) lc9Var).d.F0(this, obj, i);
                return;
            default:
                ((s2d) lc9Var).F.presentFragment(new mwb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((q2d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public u32(lc9 lc9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = lc9Var;
    }
}
