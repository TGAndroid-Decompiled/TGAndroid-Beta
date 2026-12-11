package defpackage;

import java.util.concurrent.Executor;
public final class ng2 implements Executor {
    public final byte a;
    public final Object b;

    public ng2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cr3) obj).b(runnable);
                return;
            case 1:
                ((gpb) obj).e(runnable);
                return;
            case 2:
                ((b55) obj).post(runnable);
                return;
            case 3:
                nkc.X(((e37) obj).l, runnable);
                return;
            case 4:
                ((w37) obj).m0(runnable);
                return;
            case 5:
                ((y47) obj).R(runnable);
                return;
            case 6:
                ((gz9) obj).b.post(runnable);
                return;
            default:
                ((dr3) obj).postRunnable(runnable);
                return;
        }
    }
}
