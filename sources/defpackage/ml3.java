package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class ml3 implements Runnable {
    public final byte a = 1;
    public final ol3 b;
    public final wg7 c;
    public final boolean d;

    public ml3(ol3 ol3Var, wg7 wg7Var, boolean z) {
        this.b = ol3Var;
        this.c = wg7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e vi4Var;
        byte b = this.a;
        boolean z = this.d;
        wg7 wg7Var = this.c;
        ol3 ol3Var = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var = ol3Var.b;
                if (z) {
                    vi4Var = new FiltersSetupActivity();
                } else {
                    vi4Var = new vi4(wg7Var, null);
                }
                xl3Var.presentFragment(vi4Var);
                return;
            default:
                ol3Var.b.getMessagesController().X4(wg7Var, !z);
                return;
        }
    }

    public ml3(ol3 ol3Var, boolean z, wg7 wg7Var) {
        this.b = ol3Var;
        this.d = z;
        this.c = wg7Var;
    }
}
