package defpackage;

import android.content.Context;
public final class g32 extends u0d {
    public final byte x;
    public final sb9 y;

    public g32(xy0 xy0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = xy0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        sb9 sb9Var = this.y;
        switch (b) {
            case 0:
                su2 su2Var = ((h32) ((xy0) sb9Var).f).O;
                if (su2Var != null) {
                    su2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((q1d) sb9Var).d.E0(this, obj, i);
                return;
            default:
                ((s1d) sb9Var).F.presentFragment(new svb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((q1d) this.y).d.F0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public g32(sb9 sb9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = sb9Var;
    }
}
