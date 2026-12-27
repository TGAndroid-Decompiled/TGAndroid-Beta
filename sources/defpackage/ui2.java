package defpackage;

import java.util.concurrent.Executor;
public final class ui2 implements Executor {
    public final byte a;
    public final Object b;

    public ui2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jv3) obj).b(runnable);
                return;
            case 1:
                ((mb5) obj).post(runnable);
                return;
            case 2:
                ghe.c0(((ab7) obj).l, runnable);
                return;
            case 3:
                ((sb7) obj).m0(runnable);
                return;
            case 4:
                ((uc7) obj).R(runnable);
                return;
            case 5:
                ((l9a) obj).b.post(runnable);
                return;
            default:
                ((kv3) obj).postRunnable(runnable);
                return;
        }
    }
}
