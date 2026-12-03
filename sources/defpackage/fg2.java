package defpackage;

import java.util.concurrent.Executor;
public final class fg2 implements Executor {
    public final byte a;
    public final Object b;

    public fg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uq3) obj).c(runnable);
                return;
            case 1:
                ((smb) obj).e(runnable);
                return;
            case 2:
                ((g35) obj).post(runnable);
                return;
            case 3:
                gic.X(((u17) obj).l, runnable);
                return;
            case 4:
                ((m27) obj).m0(runnable);
                return;
            case 5:
                ((o37) obj).R(runnable);
                return;
            case 6:
                ((ax9) obj).b.post(runnable);
                return;
            default:
                ((vq3) obj).postRunnable(runnable);
                return;
        }
    }
}
