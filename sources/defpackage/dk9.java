package defpackage;

import android.view.View;
public final class dk9 implements Runnable {
    public final byte a;
    public final hl9 b;
    public final ml0 c;
    public final int d;

    public dk9(hl9 hl9Var, ml0 ml0Var, int i, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = ml0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        ml0 ml0Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                if (ml0Var != null) {
                    view = hl9Var.E1(ml0Var);
                }
                if (view instanceof cp9) {
                    cp9 cp9Var = (cp9) view;
                    cp9Var.A();
                    cp9Var.getEditText().setSelection(Math.min(i, cp9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (ml0Var != null) {
                    view = hl9Var.E1(ml0Var);
                }
                if (view instanceof cp9) {
                    cp9 cp9Var2 = (cp9) view;
                    cp9Var2.A();
                    cp9Var2.getEditText().setSelection(Math.min(i, cp9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View E1 = hl9Var.E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var3 = (cp9) E1;
                    cp9Var3.A();
                    cp9Var3.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View E12 = hl9Var.E1(ml0Var);
                if (E12 instanceof cp9) {
                    cp9 cp9Var4 = (cp9) E12;
                    cp9Var4.A();
                    cp9Var4.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View E13 = hl9Var.E1(ml0Var);
                if (E13 instanceof cp9) {
                    cp9 cp9Var5 = (cp9) E13;
                    cp9Var5.A();
                    cp9Var5.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View E14 = hl9Var.E1(ml0Var);
                if (E14 instanceof cp9) {
                    cp9 cp9Var6 = (cp9) E14;
                    cp9Var6.A();
                    cp9Var6.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
