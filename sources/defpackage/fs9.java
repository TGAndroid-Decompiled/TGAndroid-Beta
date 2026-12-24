package defpackage;

import android.view.View;
public final class fs9 implements Runnable {
    public final byte a;
    public final ht9 b;
    public final vl0 c;
    public final int d;

    public fs9(ht9 ht9Var, vl0 vl0Var, int i, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = vl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        vl0 vl0Var = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                if (vl0Var != null) {
                    view = ht9Var.K1(vl0Var);
                }
                if (view instanceof dx9) {
                    dx9 dx9Var = (dx9) view;
                    dx9Var.A();
                    dx9Var.getEditText().setSelection(Math.min(i, dx9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (vl0Var != null) {
                    view = ht9Var.K1(vl0Var);
                }
                if (view instanceof dx9) {
                    dx9 dx9Var2 = (dx9) view;
                    dx9Var2.A();
                    dx9Var2.getEditText().setSelection(Math.min(i, dx9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View K1 = ht9Var.K1(vl0Var);
                if (K1 instanceof dx9) {
                    dx9 dx9Var3 = (dx9) K1;
                    dx9Var3.A();
                    dx9Var3.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View K12 = ht9Var.K1(vl0Var);
                if (K12 instanceof dx9) {
                    dx9 dx9Var4 = (dx9) K12;
                    dx9Var4.A();
                    dx9Var4.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View K13 = ht9Var.K1(vl0Var);
                if (K13 instanceof dx9) {
                    dx9 dx9Var5 = (dx9) K13;
                    dx9Var5.A();
                    dx9Var5.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View K14 = ht9Var.K1(vl0Var);
                if (K14 instanceof dx9) {
                    dx9 dx9Var6 = (dx9) K14;
                    dx9Var6.A();
                    dx9Var6.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
