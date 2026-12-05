package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class f03 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public f03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((u42) this.c).h).cancel();
                    ((u42) this.c).h = null;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                Utilities.g.b(new yw2((u42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                jw5 jw5Var = (jw5) this.c;
                try {
                    jw5Var.f.cancel();
                    jw5Var.f = null;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
                pl.e3(new iw5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    pl.e3(new kq6(this, (e97) this.b, (byte) 5));
                }
                return;
            default:
                ew2 ew2Var = (ew2) this.c;
                try {
                    ew2Var.n.cancel();
                    ew2Var.n = null;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                ew2Var.getClass();
                pl.e3(new hi9(ew2Var, (String) this.b, (byte) 27));
                return;
        }
    }
}
