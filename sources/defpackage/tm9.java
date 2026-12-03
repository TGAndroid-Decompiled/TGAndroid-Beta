package defpackage;

import android.view.View;
public final class tm9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final jl0 c;
    public final int d;

    public tm9(xn9 xn9Var, jl0 jl0Var, int i, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = jl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        jl0 jl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                if (jl0Var != null) {
                    view = xn9Var.J1(jl0Var);
                }
                if (view instanceof tr9) {
                    tr9 tr9Var = (tr9) view;
                    tr9Var.A();
                    tr9Var.getEditText().setSelection(Math.min(i, tr9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (jl0Var != null) {
                    view = xn9Var.J1(jl0Var);
                }
                if (view instanceof tr9) {
                    tr9 tr9Var2 = (tr9) view;
                    tr9Var2.A();
                    tr9Var2.getEditText().setSelection(Math.min(i, tr9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = xn9Var.J1(jl0Var);
                if (J1 instanceof tr9) {
                    tr9 tr9Var3 = (tr9) J1;
                    tr9Var3.A();
                    tr9Var3.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = xn9Var.J1(jl0Var);
                if (J12 instanceof tr9) {
                    tr9 tr9Var4 = (tr9) J12;
                    tr9Var4.A();
                    tr9Var4.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = xn9Var.J1(jl0Var);
                if (J13 instanceof tr9) {
                    tr9 tr9Var5 = (tr9) J13;
                    tr9Var5.A();
                    tr9Var5.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = xn9Var.J1(jl0Var);
                if (J14 instanceof tr9) {
                    tr9 tr9Var6 = (tr9) J14;
                    tr9Var6.A();
                    tr9Var6.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
