package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class g33 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public g33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((y62) this.c).h).cancel();
                    ((y62) this.c).h = null;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                Utilities.g.b(new a03((y62) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                d56 d56Var = (d56) this.c;
                try {
                    d56Var.f.cancel();
                    d56Var.f = null;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                cn.g3(new c56(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    cn.g3(new kt6(this, (fi7) this.b, (byte) 18));
                }
                return;
            default:
                gz2 gz2Var = (gz2) this.c;
                try {
                    gz2Var.n.cancel();
                    gz2Var.n = null;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                gz2Var.getClass();
                cn.g3(new hw9(gz2Var, (String) this.b, (byte) 23));
                return;
        }
    }
}
