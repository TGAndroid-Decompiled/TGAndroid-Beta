package defpackage;

import android.view.View;
public final class kp9 implements Runnable {
    public final byte a;
    public final mq9 b;
    public final nm0 c;
    public final int d;

    public kp9(mq9 mq9Var, nm0 nm0Var, int i, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = nm0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        nm0 nm0Var = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                if (nm0Var != null) {
                    view = mq9Var.L1(nm0Var);
                }
                if (view instanceof hu9) {
                    hu9 hu9Var = (hu9) view;
                    hu9Var.A();
                    hu9Var.getEditText().setSelection(Math.min(i, hu9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (nm0Var != null) {
                    view = mq9Var.L1(nm0Var);
                }
                if (view instanceof hu9) {
                    hu9 hu9Var2 = (hu9) view;
                    hu9Var2.A();
                    hu9Var2.getEditText().setSelection(Math.min(i, hu9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View L1 = mq9Var.L1(nm0Var);
                if (L1 instanceof hu9) {
                    hu9 hu9Var3 = (hu9) L1;
                    hu9Var3.A();
                    hu9Var3.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View L12 = mq9Var.L1(nm0Var);
                if (L12 instanceof hu9) {
                    hu9 hu9Var4 = (hu9) L12;
                    hu9Var4.A();
                    hu9Var4.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View L13 = mq9Var.L1(nm0Var);
                if (L13 instanceof hu9) {
                    hu9 hu9Var5 = (hu9) L13;
                    hu9Var5.A();
                    hu9Var5.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View L14 = mq9Var.L1(nm0Var);
                if (L14 instanceof hu9) {
                    hu9 hu9Var6 = (hu9) L14;
                    hu9Var6.A();
                    hu9Var6.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
