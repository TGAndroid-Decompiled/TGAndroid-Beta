package defpackage;

import java.util.concurrent.Executor;
public final class vf2 implements Executor {
    public final byte a;
    public final Object b;

    public vf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((aq3) obj).c(runnable);
                return;
            case 1:
                ((xjb) obj).e(runnable);
                return;
            case 2:
                ((q15) obj).post(runnable);
                return;
            case 3:
                ifc.X(((vz6) obj).l, runnable);
                return;
            case 4:
                ((n07) obj).m0(runnable);
                return;
            case 5:
                ((p17) obj).R(runnable);
                return;
            case 6:
                ((ku9) obj).b.post(runnable);
                return;
            default:
                ((bq3) obj).postRunnable(runnable);
                return;
        }
    }
}
