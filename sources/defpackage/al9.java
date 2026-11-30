package defpackage;

import android.view.View;
public final class al9 implements Runnable {
    public final byte a;
    public final em9 b;
    public final mk0 c;
    public final int d;

    public al9(em9 em9Var, mk0 mk0Var, int i, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = mk0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        mk0 mk0Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                if (mk0Var != null) {
                    view = em9Var.F1(mk0Var);
                }
                if (view instanceof aq9) {
                    aq9 aq9Var = (aq9) view;
                    aq9Var.A();
                    aq9Var.getEditText().setSelection(Math.min(i, aq9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (mk0Var != null) {
                    view = em9Var.F1(mk0Var);
                }
                if (view instanceof aq9) {
                    aq9 aq9Var2 = (aq9) view;
                    aq9Var2.A();
                    aq9Var2.getEditText().setSelection(Math.min(i, aq9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View F1 = em9Var.F1(mk0Var);
                if (F1 instanceof aq9) {
                    aq9 aq9Var3 = (aq9) F1;
                    aq9Var3.A();
                    aq9Var3.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View F12 = em9Var.F1(mk0Var);
                if (F12 instanceof aq9) {
                    aq9 aq9Var4 = (aq9) F12;
                    aq9Var4.A();
                    aq9Var4.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View F13 = em9Var.F1(mk0Var);
                if (F13 instanceof aq9) {
                    aq9 aq9Var5 = (aq9) F13;
                    aq9Var5.A();
                    aq9Var5.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View F14 = em9Var.F1(mk0Var);
                if (F14 instanceof aq9) {
                    aq9 aq9Var6 = (aq9) F14;
                    aq9Var6.A();
                    aq9Var6.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
