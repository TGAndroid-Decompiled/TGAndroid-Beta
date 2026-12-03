package defpackage;

import android.view.View;
public final class bn9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final jl0 c;

    public bn9(xn9 xn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = jl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                View J1 = xn9Var.J1(jl0Var);
                if (J1 instanceof tr9) {
                    tr9 tr9Var = (tr9) J1;
                    tr9Var.A();
                    tr9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                xn9Var.g3(jl0Var);
                return;
            case 2:
                xn9Var.g3(jl0Var);
                return;
            case 3:
                xn9Var.h3(jl0Var);
                return;
            case 4:
                xn9Var.g3(jl0Var);
                return;
            default:
                xn9Var.g3(jl0Var);
                return;
        }
    }
}
