package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class hl3 implements Runnable {
    public final byte a = 1;
    public final jl3 b;
    public final gg7 c;
    public final boolean d;

    public hl3(jl3 jl3Var, gg7 gg7Var, boolean z) {
        this.b = jl3Var;
        this.c = gg7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e hi4Var;
        byte b = this.a;
        boolean z = this.d;
        gg7 gg7Var = this.c;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                sl3 sl3Var = jl3Var.b;
                if (z) {
                    hi4Var = new FiltersSetupActivity();
                } else {
                    hi4Var = new hi4(gg7Var, null);
                }
                sl3Var.presentFragment(hi4Var);
                return;
            default:
                jl3Var.b.getMessagesController().X4(gg7Var, !z);
                return;
        }
    }

    public hl3(jl3 jl3Var, boolean z, gg7 gg7Var) {
        this.b = jl3Var;
        this.d = z;
        this.c = gg7Var;
    }
}
