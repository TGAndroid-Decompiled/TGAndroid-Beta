package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class rv4 implements Runnable {
    public final byte a;
    public final sv4 b;
    public final uv4 c;

    public rv4(sv4 sv4Var, uv4 uv4Var, byte b) {
        this.a = b;
        this.b = sv4Var;
        this.c = uv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv4 uv4Var = this.c;
        sv4 sv4Var = this.b;
        switch (b) {
            case 0:
                eu euVar = sv4Var.c.d;
                euVar.getClass();
                int S = RecyclerView.S(uv4Var);
                if (S != -1) {
                    ib9 ib9Var = euVar.U0;
                    if (ib9Var != null) {
                        ib9Var.c(S, uv4Var);
                        return;
                    }
                    jb9 jb9Var = euVar.V0;
                    if (jb9Var != null) {
                        jb9Var.h(0.0f, 0.0f, S, uv4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                eu euVar2 = sv4Var.c.d;
                euVar2.getClass();
                int S2 = RecyclerView.S(uv4Var);
                if (S2 != -1) {
                    kb9 kb9Var = euVar2.W0;
                    if (kb9Var != null) {
                        kb9Var.c(S2, uv4Var);
                        return;
                    }
                    lb9 lb9Var = euVar2.X0;
                    if (lb9Var != null) {
                        lb9Var.mo23h(0.0f, 0.0f, S2, uv4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
