package defpackage;

import android.content.Context;
public final class v52 extends shd {
    public final byte x;
    public final tn9 y;

    public v52(h11 h11Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = h11Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        tn9 tn9Var = this.y;
        switch (b) {
            case 0:
                my2 my2Var = ((w52) ((h11) tn9Var).f).R;
                if (my2Var != null) {
                    my2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((sid) tn9Var).d.N0(this, obj, i);
                return;
            default:
                ((tid) tn9Var).I.presentFragment(new y9c(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((sid) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public v52(tn9 tn9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = tn9Var;
    }
}
