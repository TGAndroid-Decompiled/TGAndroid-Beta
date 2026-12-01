package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class sv4 implements Runnable {
    public final byte a;
    public final tv4 b;
    public final vv4 c;

    public sv4(tv4 tv4Var, vv4 vv4Var, byte b) {
        this.a = b;
        this.b = tv4Var;
        this.c = vv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vv4 vv4Var = this.c;
        tv4 tv4Var = this.b;
        switch (b) {
            case 0:
                eu euVar = tv4Var.c.d;
                euVar.getClass();
                int S = RecyclerView.S(vv4Var);
                if (S != -1) {
                    hb9 hb9Var = euVar.U0;
                    if (hb9Var != null) {
                        hb9Var.c(S, vv4Var);
                        return;
                    }
                    ib9 ib9Var = euVar.V0;
                    if (ib9Var != null) {
                        ib9Var.h(0.0f, 0.0f, S, vv4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                eu euVar2 = tv4Var.c.d;
                euVar2.getClass();
                int S2 = RecyclerView.S(vv4Var);
                if (S2 != -1) {
                    jb9 jb9Var = euVar2.W0;
                    if (jb9Var != null) {
                        jb9Var.c(S2, vv4Var);
                        return;
                    }
                    kb9 kb9Var = euVar2.X0;
                    if (kb9Var != null) {
                        kb9Var.mo23h(0.0f, 0.0f, S2, vv4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
