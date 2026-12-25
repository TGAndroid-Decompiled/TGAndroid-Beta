package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class e33 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public e33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((w62) this.c).h).cancel();
                    ((w62) this.c).h = null;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                Utilities.g.b(new yz2((w62) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                a56 a56Var = (a56) this.c;
                try {
                    a56Var.f.cancel();
                    a56Var.f = null;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
                cn.g3(new z46(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    cn.g3(new ht6(this, (qh7) this.b, (byte) 17));
                }
                return;
            default:
                ez2 ez2Var = (ez2) this.c;
                try {
                    ez2Var.n.cancel();
                    ez2Var.n = null;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                ez2Var.getClass();
                cn.g3(new qy9(ez2Var, (String) this.b, (byte) 19));
                return;
        }
    }
}
