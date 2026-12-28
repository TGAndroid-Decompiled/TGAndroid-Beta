package defpackage;

import java.util.concurrent.Executor;
public final class ig2 implements Executor {
    public final byte a;
    public final Object b;

    public ig2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((is3) obj).b(runnable);
                return;
            case 1:
                ((j75) obj).post(runnable);
                return;
            case 2:
                t7f.c0(((d47) obj).l, runnable);
                return;
            case 3:
                ((v47) obj).m0(runnable);
                return;
            case 4:
                ((x57) obj).R(runnable);
                return;
            case 5:
                ((wz9) obj).b.post(runnable);
                return;
            default:
                ((js3) obj).postRunnable(runnable);
                return;
        }
    }
}
