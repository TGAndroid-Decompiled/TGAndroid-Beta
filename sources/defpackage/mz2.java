package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class mz2 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public mz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((h42) this.c).h).cancel();
                    ((h42) this.c).h = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                Utilities.g.c(new fw2((h42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                fv5 fv5Var = (fv5) this.c;
                try {
                    fv5Var.f.cancel();
                    fv5Var.f = null;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                gl.d3(new ev5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    gl.d3(new sq6(this, (z77) this.b, (byte) 3));
                }
                return;
            default:
                b0a b0aVar = (b0a) this.c;
                try {
                    b0aVar.n.cancel();
                    b0aVar.n = null;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                b0aVar.getClass();
                gl.d3(new fq9(b0aVar, (String) this.b, (byte) 16));
                return;
        }
    }
}
