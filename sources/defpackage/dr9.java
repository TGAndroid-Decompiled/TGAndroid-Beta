package defpackage;

import android.view.View;
public final class dr9 implements Runnable {
    public final byte a;
    public final fs9 b;
    public final nm0 c;
    public final int d;

    public dr9(fs9 fs9Var, nm0 nm0Var, int i, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = nm0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        nm0 nm0Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                if (nm0Var != null) {
                    view = fs9Var.L1(nm0Var);
                }
                if (view instanceof bw9) {
                    bw9 bw9Var = (bw9) view;
                    bw9Var.A();
                    bw9Var.getEditText().setSelection(Math.min(i, bw9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (nm0Var != null) {
                    view = fs9Var.L1(nm0Var);
                }
                if (view instanceof bw9) {
                    bw9 bw9Var2 = (bw9) view;
                    bw9Var2.A();
                    bw9Var2.getEditText().setSelection(Math.min(i, bw9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View L1 = fs9Var.L1(nm0Var);
                if (L1 instanceof bw9) {
                    bw9 bw9Var3 = (bw9) L1;
                    bw9Var3.A();
                    bw9Var3.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View L12 = fs9Var.L1(nm0Var);
                if (L12 instanceof bw9) {
                    bw9 bw9Var4 = (bw9) L12;
                    bw9Var4.A();
                    bw9Var4.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View L13 = fs9Var.L1(nm0Var);
                if (L13 instanceof bw9) {
                    bw9 bw9Var5 = (bw9) L13;
                    bw9Var5.A();
                    bw9Var5.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View L14 = fs9Var.L1(nm0Var);
                if (L14 instanceof bw9) {
                    bw9 bw9Var6 = (bw9) L14;
                    bw9Var6.A();
                    bw9Var6.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
