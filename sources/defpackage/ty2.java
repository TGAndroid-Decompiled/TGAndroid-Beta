package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class ty2 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public ty2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((r32) this.c).h).cancel();
                    ((r32) this.c).h = null;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                Utilities.g.c(new mv2((r32) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                hu5 hu5Var = (hu5) this.c;
                try {
                    hu5Var.f.cancel();
                    hu5Var.f = null;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                hl.d3(new gu5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    hl.d3(new vp6(this, (a77) this.b, (byte) 4));
                }
                return;
            default:
                cz9 cz9Var = (cz9) this.c;
                try {
                    cz9Var.n.cancel();
                    cz9Var.n = null;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                cz9Var.getClass();
                hl.d3(new fp9(cz9Var, (String) this.b, (byte) 16));
                return;
        }
    }
}
