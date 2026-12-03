package defpackage;

import java.util.concurrent.Executor;
public final class gg2 implements Executor {
    public final byte a;
    public final Object b;

    public gg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vq3) obj).b(runnable);
                return;
            case 1:
                ((tmb) obj).e(runnable);
                return;
            case 2:
                ((i35) obj).post(runnable);
                return;
            case 3:
                hic.X(((w17) obj).l, runnable);
                return;
            case 4:
                ((o27) obj).m0(runnable);
                return;
            case 5:
                ((q37) obj).R(runnable);
                return;
            case 6:
                ((bx9) obj).b.post(runnable);
                return;
            default:
                ((wq3) obj).postRunnable(runnable);
                return;
        }
    }
}
