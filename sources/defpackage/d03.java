package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class d03 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public d03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((t42) this.c).h).cancel();
                    ((t42) this.c).h = null;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                Utilities.g.b(new yw2((t42) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                hz5 hz5Var = (hz5) this.c;
                try {
                    hz5Var.f.cancel();
                    hz5Var.f = null;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                nm.h3(new gz5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    nm.h3(new vm6(this, (xa7) this.b, (byte) 17));
                }
                return;
            default:
                o3a o3aVar = (o3a) this.c;
                try {
                    o3aVar.n.cancel();
                    o3aVar.n = null;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                o3aVar.getClass();
                nm.h3(new or9(o3aVar, (String) this.b, (byte) 18));
                return;
        }
    }
}
