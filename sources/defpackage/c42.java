package defpackage;

import android.content.Context;
public final class c42 extends i4d {
    public final byte x;
    public final gf9 y;

    public c42(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        gf9 gf9Var = this.y;
        switch (b) {
            case 0:
                vv2 vv2Var = ((d42) ((uz0) gf9Var).f).O;
                if (vv2Var != null) {
                    vv2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((i5d) gf9Var).d.F0(this, obj, i);
                return;
            default:
                ((j5d) gf9Var).F.presentFragment(new dzb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((i5d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public c42(gf9 gf9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = gf9Var;
    }
}
