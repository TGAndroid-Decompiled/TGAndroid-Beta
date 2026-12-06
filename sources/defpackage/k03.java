package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class k03 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public k03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((z42) this.c).h).cancel();
                    ((z42) this.c).h = null;
                } catch (Exception e) {
                    if4.g(e, true);
                }
                Utilities.g.b(new dx2((z42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                ow5 ow5Var = (ow5) this.c;
                try {
                    ow5Var.f.cancel();
                    ow5Var.f = null;
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                ul.e3(new nw5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    ul.e3(new qq6(this, (k97) this.b, (byte) 5));
                }
                return;
            default:
                n2a n2aVar = (n2a) this.c;
                try {
                    n2aVar.n.cancel();
                    n2aVar.n = null;
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                n2aVar.getClass();
                ul.e3(new si9(n2aVar, (String) this.b, (byte) 27));
                return;
        }
    }
}
