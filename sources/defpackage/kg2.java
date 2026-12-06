package defpackage;

import java.util.concurrent.Executor;
public final class kg2 implements Executor {
    public final byte a;
    public final Object b;

    public kg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ar3) obj).b(runnable);
                return;
            case 1:
                ((oob) obj).e(runnable);
                return;
            case 2:
                ((w35) obj).post(runnable);
                return;
            case 3:
                dkc.X(((m27) obj).l, runnable);
                return;
            case 4:
                ((e37) obj).m0(runnable);
                return;
            case 5:
                ((g47) obj).R(runnable);
                return;
            case 6:
                ((uy9) obj).b.post(runnable);
                return;
            default:
                ((br3) obj).postRunnable(runnable);
                return;
        }
    }
}
