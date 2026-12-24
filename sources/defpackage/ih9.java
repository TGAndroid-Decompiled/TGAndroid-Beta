package defpackage;
public final class ih9 implements Runnable {
    public final byte a;
    public final mh9 b;

    public ih9(mh9 mh9Var, byte b) {
        this.a = b;
        this.b = mh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mh9 mh9Var = this.b;
        switch (b) {
            case 0:
                if (mh9Var.h == null && mh9Var.d != null && !mh9Var.isFinished && mh9Var.getParentActivity() != null) {
                    mh9Var.n0(mh9Var.d.H0(), 0.0f, true);
                    mh9Var.h.setVisibility(4);
                    q54 q54Var = mh9Var.y;
                    if (q54Var != null) {
                        q54Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                q54 q54Var2 = mh9Var.y;
                if (q54Var2 != null) {
                    q54Var2.invalidate();
                }
                mh9Var.u0();
                return;
            default:
                mh9Var.s0();
                return;
        }
    }
}
