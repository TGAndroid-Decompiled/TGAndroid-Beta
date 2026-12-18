package defpackage;

import android.view.View;
public final class gx9 implements Runnable {
    public final byte a;
    public final ky9 b;
    public final mm0 c;
    public final int d;

    public gx9(ky9 ky9Var, mm0 mm0Var, int i, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = mm0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        mm0 mm0Var = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                if (mm0Var != null) {
                    view = ky9Var.J1(mm0Var);
                }
                if (view instanceof g2a) {
                    g2a g2aVar = (g2a) view;
                    g2aVar.A();
                    g2aVar.getEditText().setSelection(Math.min(i, g2aVar.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (mm0Var != null) {
                    view = ky9Var.J1(mm0Var);
                }
                if (view instanceof g2a) {
                    g2a g2aVar2 = (g2a) view;
                    g2aVar2.A();
                    g2aVar2.getEditText().setSelection(Math.min(i, g2aVar2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = ky9Var.J1(mm0Var);
                if (J1 instanceof g2a) {
                    g2a g2aVar3 = (g2a) J1;
                    g2aVar3.A();
                    g2aVar3.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = ky9Var.J1(mm0Var);
                if (J12 instanceof g2a) {
                    g2a g2aVar4 = (g2a) J12;
                    g2aVar4.A();
                    g2aVar4.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = ky9Var.J1(mm0Var);
                if (J13 instanceof g2a) {
                    g2a g2aVar5 = (g2a) J13;
                    g2aVar5.A();
                    g2aVar5.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = ky9Var.J1(mm0Var);
                if (J14 instanceof g2a) {
                    g2a g2aVar6 = (g2a) J14;
                    g2aVar6.A();
                    g2aVar6.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
