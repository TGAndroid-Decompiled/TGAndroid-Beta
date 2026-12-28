package defpackage;

import android.view.View;
public final class rp9 implements Runnable {
    public final byte a;
    public final mq9 b;
    public final nm0 c;

    public rp9(mq9 mq9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = nm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                View L1 = mq9Var.L1(nm0Var);
                if (L1 instanceof hu9) {
                    hu9 hu9Var = (hu9) L1;
                    hu9Var.A();
                    hu9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                mq9Var.i3(nm0Var);
                return;
            case 2:
                mq9Var.i3(nm0Var);
                return;
            case 3:
                mq9Var.j3(nm0Var);
                return;
            case 4:
                mq9Var.i3(nm0Var);
                return;
            default:
                mq9Var.i3(nm0Var);
                return;
        }
    }
}
