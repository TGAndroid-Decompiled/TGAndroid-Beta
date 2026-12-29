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
                    ug4.g(e, true);
                }
                Utilities.g.b(new zw2((u42) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                jz5 jz5Var = (jz5) this.c;
                try {
                    jz5Var.f.cancel();
                    jz5Var.f = null;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
                nm.h3(new iz5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    nm.h3(new dn6(this, (dc7) this.b, (byte) 20));
                }
                return;
            default:
                j5a j5aVar = (j5a) this.c;
                try {
                    j5aVar.n.cancel();
                    j5aVar.n = null;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                j5aVar.getClass();
                nm.h3(new po9(j5aVar, (String) this.b, (byte) 23));
                return;
        }
    }
}
