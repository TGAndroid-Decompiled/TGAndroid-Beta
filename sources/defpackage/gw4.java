package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gw4 implements Runnable {
    public final byte a;
    public final hw4 b;
    public final jw4 c;

    public gw4(hw4 hw4Var, jw4 jw4Var, byte b) {
        this.a = b;
        this.b = hw4Var;
        this.c = jw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jw4 jw4Var = this.c;
        hw4 hw4Var = this.b;
        switch (b) {
            case 0:
                pv pvVar = hw4Var.c.d;
                pvVar.getClass();
                int U = RecyclerView.U(jw4Var);
                if (U != -1) {
                    fb9 fb9Var = pvVar.X0;
                    if (fb9Var != null) {
                        fb9Var.f(U, jw4Var);
                        return;
                    }
                    gb9 gb9Var = pvVar.Y0;
                    if (gb9Var != null) {
                        gb9Var.e(0.0f, 0.0f, U, jw4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                pv pvVar2 = hw4Var.c.d;
                pvVar2.getClass();
                int U2 = RecyclerView.U(jw4Var);
                if (U2 != -1) {
                    hb9 hb9Var = pvVar2.Z0;
                    if (hb9Var != null) {
                        hb9Var.f(U2, jw4Var);
                        return;
                    }
                    ib9 ib9Var = pvVar2.a1;
                    if (ib9Var != null) {
                        ib9Var.mo11e(0.0f, 0.0f, U2, jw4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
