package defpackage;

import org.telegram.ui.LaunchActivity;
public final class gk3 implements Runnable {
    public final byte a;
    public final an3 b;
    public final wrb c;
    public final LaunchActivity d;

    public gk3(an3 an3Var, wrb wrbVar, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = an3Var;
        this.c = wrbVar;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        wrb wrbVar = this.c;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.l4(wrbVar, launchActivity);
                return;
            default:
                an3Var.j4(wrbVar, launchActivity);
                return;
        }
    }
}
