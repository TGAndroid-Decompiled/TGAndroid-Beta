package defpackage;

import android.content.Context;
public final class q52 extends j2f {
    public final byte x;
    public final no9 y;

    public q52(c11 c11Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = c11Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        no9 no9Var = this.y;
        switch (b) {
            case 0:
                gy2 gy2Var = ((r52) ((c11) no9Var).f).R;
                if (gy2Var != null) {
                    gy2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((i3f) no9Var).d.N0(this, obj, i);
                return;
            default:
                ((j3f) no9Var).I.presentFragment(new jud(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((i3f) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public q52(no9 no9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = no9Var;
    }
}
