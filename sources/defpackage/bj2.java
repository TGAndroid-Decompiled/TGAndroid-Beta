package defpackage;

import java.util.concurrent.Executor;
public final class bj2 implements Executor {
    public final byte a;
    public final Object b;

    public bj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nv3) obj).b(runnable);
                return;
            case 1:
                ((pb5) obj).post(runnable);
                return;
            case 2:
                swc.c0(((ta7) obj).l, runnable);
                return;
            case 3:
                ((lb7) obj).m0(runnable);
                return;
            case 4:
                ((nc7) obj).R(runnable);
                return;
            case 5:
                ((s8a) obj).b.post(runnable);
                return;
            default:
                ((ov3) obj).postRunnable(runnable);
                return;
        }
    }
}
