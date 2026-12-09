package defpackage;

import android.view.View;
public final class np9 implements Runnable {
    public final byte a;
    public final jq9 b;
    public final vl0 c;

    public np9(jq9 jq9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                View J1 = jq9Var.J1(vl0Var);
                if (J1 instanceof fu9) {
                    fu9 fu9Var = (fu9) J1;
                    fu9Var.A();
                    fu9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                jq9Var.g3(vl0Var);
                return;
            case 2:
                jq9Var.g3(vl0Var);
                return;
            case 3:
                jq9Var.h3(vl0Var);
                return;
            case 4:
                jq9Var.g3(vl0Var);
                return;
            default:
                jq9Var.g3(vl0Var);
                return;
        }
    }
}
