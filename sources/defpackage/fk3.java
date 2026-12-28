package defpackage;

import org.telegram.ui.LaunchActivity;
public final class fk3 implements Runnable {
    public final byte a;
    public final zm3 b;
    public final ppb c;
    public final LaunchActivity d;

    public fk3(zm3 zm3Var, ppb ppbVar, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = zm3Var;
        this.c = ppbVar;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        ppb ppbVar = this.c;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.l4(ppbVar, launchActivity);
                return;
            default:
                zm3Var.j4(ppbVar, launchActivity);
                return;
        }
    }
}
