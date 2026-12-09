package defpackage;

import android.view.View;
public final class fp9 implements Runnable {
    public final byte a;
    public final jq9 b;
    public final vl0 c;
    public final int d;

    public fp9(jq9 jq9Var, vl0 vl0Var, int i, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = vl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        vl0 vl0Var = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                if (vl0Var != null) {
                    view = jq9Var.J1(vl0Var);
                }
                if (view instanceof fu9) {
                    fu9 fu9Var = (fu9) view;
                    fu9Var.A();
                    fu9Var.getEditText().setSelection(Math.min(i, fu9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (vl0Var != null) {
                    view = jq9Var.J1(vl0Var);
                }
                if (view instanceof fu9) {
                    fu9 fu9Var2 = (fu9) view;
                    fu9Var2.A();
                    fu9Var2.getEditText().setSelection(Math.min(i, fu9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = jq9Var.J1(vl0Var);
                if (J1 instanceof fu9) {
                    fu9 fu9Var3 = (fu9) J1;
                    fu9Var3.A();
                    fu9Var3.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = jq9Var.J1(vl0Var);
                if (J12 instanceof fu9) {
                    fu9 fu9Var4 = (fu9) J12;
                    fu9Var4.A();
                    fu9Var4.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = jq9Var.J1(vl0Var);
                if (J13 instanceof fu9) {
                    fu9 fu9Var5 = (fu9) J13;
                    fu9Var5.A();
                    fu9Var5.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = jq9Var.J1(vl0Var);
                if (J14 instanceof fu9) {
                    fu9 fu9Var6 = (fu9) J14;
                    fu9Var6.A();
                    fu9Var6.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
