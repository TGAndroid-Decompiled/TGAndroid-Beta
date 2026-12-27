package defpackage;

import android.view.View;
public final class ry9 implements Runnable {
    public final byte a;
    public final uz9 b;
    public final jn0 c;
    public final int d;

    public ry9(uz9 uz9Var, jn0 jn0Var, int i, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = jn0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        jn0 jn0Var = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                if (jn0Var != null) {
                    view = uz9Var.L1(jn0Var);
                }
                if (view instanceof p3a) {
                    p3a p3aVar = (p3a) view;
                    p3aVar.A();
                    p3aVar.getEditText().setSelection(Math.min(i, p3aVar.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (jn0Var != null) {
                    view = uz9Var.L1(jn0Var);
                }
                if (view instanceof p3a) {
                    p3a p3aVar2 = (p3a) view;
                    p3aVar2.A();
                    p3aVar2.getEditText().setSelection(Math.min(i, p3aVar2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View L1 = uz9Var.L1(jn0Var);
                if (L1 instanceof p3a) {
                    p3a p3aVar3 = (p3a) L1;
                    p3aVar3.A();
                    p3aVar3.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View L12 = uz9Var.L1(jn0Var);
                if (L12 instanceof p3a) {
                    p3a p3aVar4 = (p3a) L12;
                    p3aVar4.A();
                    p3aVar4.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View L13 = uz9Var.L1(jn0Var);
                if (L13 instanceof p3a) {
                    p3a p3aVar5 = (p3a) L13;
                    p3aVar5.A();
                    p3aVar5.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar5.getEditText().length())));
                    return;
                }
                return;
            default:
                View L14 = uz9Var.L1(jn0Var);
                if (L14 instanceof p3a) {
                    p3a p3aVar6 = (p3a) L14;
                    p3aVar6.A();
                    p3aVar6.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
