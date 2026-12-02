package defpackage;

import android.view.View;
public final class cn9 implements Runnable {
    public final byte a;
    public final yn9 b;
    public final jl0 c;

    public cn9(yn9 yn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = jl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                View J1 = yn9Var.J1(jl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                yn9Var.g3(jl0Var);
                return;
            case 2:
                yn9Var.g3(jl0Var);
                return;
            case 3:
                yn9Var.h3(jl0Var);
                return;
            case 4:
                yn9Var.g3(jl0Var);
                return;
            default:
                yn9Var.g3(jl0Var);
                return;
        }
    }
}
