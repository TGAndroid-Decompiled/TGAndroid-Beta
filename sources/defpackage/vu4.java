package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class vu4 implements Runnable {
    public final byte a;
    public final wu4 b;
    public final yu4 c;

    public vu4(wu4 wu4Var, yu4 yu4Var, byte b) {
        this.a = b;
        this.b = wu4Var;
        this.c = yu4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yu4 yu4Var = this.c;
        wu4 wu4Var = this.b;
        switch (b) {
            case 0:
                fu fuVar = wu4Var.c.d;
                fuVar.getClass();
                int S = RecyclerView.S(yu4Var);
                if (S != -1) {
                    fa9 fa9Var = fuVar.U0;
                    if (fa9Var != null) {
                        fa9Var.d(S, yu4Var);
                        return;
                    }
                    ga9 ga9Var = fuVar.V0;
                    if (ga9Var != null) {
                        ga9Var.h(0.0f, 0.0f, S, yu4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                fu fuVar2 = wu4Var.c.d;
                fuVar2.getClass();
                int S2 = RecyclerView.S(yu4Var);
                if (S2 != -1) {
                    ha9 ha9Var = fuVar2.W0;
                    if (ha9Var != null) {
                        ha9Var.d(S2, yu4Var);
                        return;
                    }
                    ia9 ia9Var = fuVar2.X0;
                    if (ia9Var != null) {
                        ia9Var.mo20h(0.0f, 0.0f, S2, yu4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
