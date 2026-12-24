package defpackage;

import android.content.Context;
public final class s32 extends m9d {
    public final byte x;
    public final ai9 y;

    public s32(qz0 qz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = qz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        ai9 ai9Var = this.y;
        switch (b) {
            case 0:
                dw2 dw2Var = ((t32) ((qz0) ai9Var).f).O;
                if (dw2Var != null) {
                    dw2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((mad) ai9Var).d.G0(this, obj, i);
                return;
            default:
                ((nad) ai9Var).F.presentFragment(new k3c(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((mad) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public s32(ai9 ai9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = ai9Var;
    }
}
