package defpackage;

import java.util.concurrent.Executor;
public final class dj2 implements Executor {
    public final byte a;
    public final Object b;

    public dj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pv3) obj).b(runnable);
                return;
            case 1:
                ((sb5) obj).post(runnable);
                return;
            case 2:
                ayc.c0(((ib7) obj).l, runnable);
                return;
            case 3:
                ((ac7) obj).m0(runnable);
                return;
            case 4:
                ((cd7) obj).R(runnable);
                return;
            case 5:
                ((s9a) obj).b.post(runnable);
                return;
            default:
                ((qv3) obj).postRunnable(runnable);
                return;
        }
    }
}
