package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class p03 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public p03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((d52) this.c).h).cancel();
                    ((d52) this.c).h = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                Utilities.g.b(new ix2((d52) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                tx5 tx5Var = (tx5) this.c;
                try {
                    tx5Var.f.cancel();
                    tx5Var.f = null;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                bm.f3(new sx5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    bm.f3(new qn6(this, (pa7) this.b, (byte) 8));
                }
                return;
            default:
                i3a i3aVar = (i3a) this.c;
                try {
                    i3aVar.n.cancel();
                    i3aVar.n = null;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                i3aVar.getClass();
                bm.f3(new wx9(i3aVar, (String) this.b, (byte) 5));
                return;
        }
    }
}
