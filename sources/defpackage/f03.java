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
                    ve4.g(e, true);
                }
                Utilities.g.c(new yw2((u42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                aw5 aw5Var = (aw5) this.c;
                try {
                    aw5Var.f.cancel();
                    aw5Var.f = null;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                ol.d3(new zv5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    ol.d3(new mr6(this, (t87) this.b, (byte) 3));
                }
                return;
            default:
                v0a v0aVar = (v0a) this.c;
                try {
                    v0aVar.n.cancel();
                    v0aVar.n = null;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                v0aVar.getClass();
                ol.d3(new ap9(v0aVar, (String) this.b, (byte) 17));
                return;
        }
    }
}
