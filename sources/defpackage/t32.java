package defpackage;

import android.content.Context;
public final class t32 extends g3d {
    public final byte x;
    public final sd9 y;

    public t32(kz0 kz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = kz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        sd9 sd9Var = this.y;
        switch (b) {
            case 0:
                lv2 lv2Var = ((u32) ((kz0) sd9Var).f).O;
                if (lv2Var != null) {
                    lv2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((f4d) sd9Var).d.F0(this, obj, i);
                return;
            default:
                ((h4d) sd9Var).F.presentFragment(new cyb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((f4d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public t32(sd9 sd9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = sd9Var;
    }
}
