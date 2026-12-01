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
                    eb9 eb9Var = euVar.U0;
                    if (eb9Var != null) {
                        eb9Var.c(S, uv4Var);
                        return;
                    }
                    fb9 fb9Var = euVar.V0;
                    if (fb9Var != null) {
                        fb9Var.h(0.0f, 0.0f, S, uv4Var);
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
                    gb9 gb9Var = euVar2.W0;
                    if (gb9Var != null) {
                        gb9Var.c(S2, uv4Var);
                        return;
                    }
                    hb9 hb9Var = euVar2.X0;
                    if (hb9Var != null) {
                        hb9Var.mo21h(0.0f, 0.0f, S2, uv4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
