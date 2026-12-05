package defpackage;

import android.view.View;
public final class ao9 implements Runnable {
    public final byte a;
    public final dp9 b;
    public final kl0 c;
    public final int d;

    public ao9(dp9 dp9Var, kl0 kl0Var, int i, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = kl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        kl0 kl0Var = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                if (kl0Var != null) {
                    view = dp9Var.I1(kl0Var);
                }
                if (view instanceof zs9) {
                    zs9 zs9Var = (zs9) view;
                    zs9Var.A();
                    zs9Var.getEditText().setSelection(Math.min(i, zs9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (kl0Var != null) {
                    view = dp9Var.I1(kl0Var);
                }
                if (view instanceof zs9) {
                    zs9 zs9Var2 = (zs9) view;
                    zs9Var2.A();
                    zs9Var2.getEditText().setSelection(Math.min(i, zs9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View I1 = dp9Var.I1(kl0Var);
                if (I1 instanceof zs9) {
                    zs9 zs9Var3 = (zs9) I1;
                    zs9Var3.A();
                    zs9Var3.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View I12 = dp9Var.I1(kl0Var);
                if (I12 instanceof zs9) {
                    zs9 zs9Var4 = (zs9) I12;
                    zs9Var4.A();
                    zs9Var4.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View I13 = dp9Var.I1(kl0Var);
                if (I13 instanceof zs9) {
                    zs9 zs9Var5 = (zs9) I13;
                    zs9Var5.A();
                    zs9Var5.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View I14 = dp9Var.I1(kl0Var);
                if (I14 instanceof zs9) {
                    zs9 zs9Var6 = (zs9) I14;
                    zs9Var6.A();
                    zs9Var6.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
