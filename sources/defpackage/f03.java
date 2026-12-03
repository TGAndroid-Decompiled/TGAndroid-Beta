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
                    ue4.g(e, true);
                }
                Utilities.g.c(new yw2((u42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                zv5 zv5Var = (zv5) this.c;
                try {
                    zv5Var.f.cancel();
                    zv5Var.f = null;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                ol.d3(new yv5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    ol.d3(new lr6(this, (s87) this.b, (byte) 3));
                }
                return;
            default:
                u0a u0aVar = (u0a) this.c;
                try {
                    u0aVar.n.cancel();
                    u0aVar.n = null;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                u0aVar.getClass();
                ol.d3(new zo9(u0aVar, (String) this.b, (byte) 17));
                return;
        }
    }
}
