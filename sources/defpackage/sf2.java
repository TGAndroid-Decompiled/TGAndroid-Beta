package defpackage;

import java.util.concurrent.Executor;
public final class sf2 implements Executor {
    public final byte a;
    public final Object b;

    public sf2(Object obj, byte b) {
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
                ((zlb) obj).e(runnable);
                return;
            case 2:
                ((n25) obj).post(runnable);
                return;
            case 3:
                jhc.X(((c17) obj).l, runnable);
                return;
            case 4:
                ((u17) obj).m0(runnable);
                return;
            case 5:
                ((w27) obj).R(runnable);
                return;
            case 6:
                ((lw9) obj).b.post(runnable);
                return;
            default:
                ((bq3) obj).postRunnable(runnable);
                return;
        }
    }
}
