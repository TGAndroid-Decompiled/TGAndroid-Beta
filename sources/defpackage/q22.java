package defpackage;

import android.content.Context;
public final class q22 extends rzc {
    public final byte x;
    public final qa9 y;

    public q22(my0 my0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = my0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        qa9 qa9Var = this.y;
        switch (b) {
            case 0:
                yt2 yt2Var = ((r22) ((my0) qa9Var).f).y;
                if (yt2Var != null) {
                    yt2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((n0d) qa9Var).d.E0(this, obj, i);
                return;
            default:
                ((p0d) qa9Var).F.presentFragment(new nub(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((n0d) this.y).d.F0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public q22(qa9 qa9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = qa9Var;
    }
}
