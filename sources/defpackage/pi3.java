package defpackage;

import org.telegram.ui.LaunchActivity;
public final class pi3 implements Runnable {
    public final byte a;
    public final jl3 b;
    public final mkb c;
    public final LaunchActivity d;

    public pi3(jl3 jl3Var, mkb mkbVar, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = jl3Var;
        this.c = mkbVar;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        mkb mkbVar = this.c;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.l4(mkbVar, launchActivity);
                return;
            default:
                jl3Var.j4(mkbVar, launchActivity);
                return;
        }
    }
}
