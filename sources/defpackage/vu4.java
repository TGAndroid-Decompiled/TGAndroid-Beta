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
                fv fvVar = wu4Var.c.d;
                fvVar.getClass();
                int S = RecyclerView.S(yu4Var);
                if (S != -1) {
                    i99 i99Var = fvVar.U0;
                    if (i99Var != null) {
                        i99Var.d(S, yu4Var);
                        return;
                    }
                    j99 j99Var = fvVar.V0;
                    if (j99Var != null) {
                        j99Var.h(0.0f, 0.0f, S, yu4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                fv fvVar2 = wu4Var.c.d;
                fvVar2.getClass();
                int S2 = RecyclerView.S(yu4Var);
                if (S2 != -1) {
                    k99 k99Var = fvVar2.W0;
                    if (k99Var != null) {
                        k99Var.d(S2, yu4Var);
                        return;
                    }
                    l99 l99Var = fvVar2.X0;
                    if (l99Var != null) {
                        l99Var.mo22h(0.0f, 0.0f, S2, yu4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
