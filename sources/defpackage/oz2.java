package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class oz2 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public oz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((n42) this.c).h).cancel();
                    ((n42) this.c).h = null;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                Utilities.g.c(new hw2((n42) this.c, (String) this.b, (byte) 4));
                return;
            case 1:
                zt5 zt5Var = (zt5) this.c;
                try {
                    zt5Var.f.cancel();
                    zt5Var.f = null;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                hm.c3(new yt5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    hm.c3(new mp6(this, (s67) this.b, (byte) 4));
                }
                return;
            default:
                dy9 dy9Var = (dy9) this.c;
                try {
                    dy9Var.n.cancel();
                    dy9Var.n = null;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                dy9Var.getClass();
                hm.c3(new op9(dy9Var, (String) this.b, (byte) 13));
                return;
        }
    }
}
