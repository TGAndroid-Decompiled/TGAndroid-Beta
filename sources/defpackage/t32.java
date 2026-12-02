package defpackage;

import android.content.Context;
public final class t32 extends q1d {
    public final byte x;
    public final lc9 y;

    public t32(jz0 jz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = jz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        lc9 lc9Var = this.y;
        switch (b) {
            case 0:
                lv2 lv2Var = ((u32) ((jz0) lc9Var).f).O;
                if (lv2Var != null) {
                    lv2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((q2d) lc9Var).d.F0(this, obj, i);
                return;
            default:
                ((s2d) lc9Var).F.presentFragment(new nwb(obj, null, true));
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

    public t32(lc9 lc9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = lc9Var;
    }
}
