package defpackage;

import android.content.Context;
public final class g32 extends r0d {
    public final byte x;
    public final pb9 y;

    public g32(xy0 xy0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = xy0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        pb9 pb9Var = this.y;
        switch (b) {
            case 0:
                su2 su2Var = ((h32) ((xy0) pb9Var).f).O;
                if (su2Var != null) {
                    su2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((n1d) pb9Var).d.E0(this, obj, i);
                return;
            default:
                ((p1d) pb9Var).F.presentFragment(new pvb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((n1d) this.y).d.F0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public g32(pb9 pb9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = pb9Var;
    }
}
