package defpackage;

import android.view.View;
public final class ml9 implements Runnable {
    public final byte a;
    public final om9 b;
    public final hm0 c;
    public final int d;

    public ml9(om9 om9Var, hm0 hm0Var, int i, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = hm0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        hm0 hm0Var = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                if (hm0Var != null) {
                    view = om9Var.L1(hm0Var);
                }
                if (view instanceof cq9) {
                    cq9 cq9Var = (cq9) view;
                    cq9Var.A();
                    cq9Var.getEditText().setSelection(Math.min(i, cq9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (hm0Var != null) {
                    view = om9Var.L1(hm0Var);
                }
                if (view instanceof cq9) {
                    cq9 cq9Var2 = (cq9) view;
                    cq9Var2.A();
                    cq9Var2.getEditText().setSelection(Math.min(i, cq9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View L1 = om9Var.L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var3 = (cq9) L1;
                    cq9Var3.A();
                    cq9Var3.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View L12 = om9Var.L1(hm0Var);
                if (L12 instanceof cq9) {
                    cq9 cq9Var4 = (cq9) L12;
                    cq9Var4.A();
                    cq9Var4.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View L13 = om9Var.L1(hm0Var);
                if (L13 instanceof cq9) {
                    cq9 cq9Var5 = (cq9) L13;
                    cq9Var5.A();
                    cq9Var5.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View L14 = om9Var.L1(hm0Var);
                if (L14 instanceof cq9) {
                    cq9 cq9Var6 = (cq9) L14;
                    cq9Var6.A();
                    cq9Var6.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
