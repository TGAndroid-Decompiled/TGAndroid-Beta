package defpackage;

import java.util.concurrent.Executor;
public final class pq3 implements Executor {
    public static final pq3 b = new pq3((byte) 0);
    public static final pq3 c = new pq3((byte) 1);
    public static final pq3 d = new pq3((byte) 2);
    public static final pq3 e = new pq3((byte) 3);
    public final byte a;

    public pq3(byte b2) {
        this.a = b2;
    }

    @Override
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                return;
            case 1:
                runnable.run();
                return;
            case 2:
                runnable.run();
                return;
            default:
                runnable.run();
                return;
        }
    }
}
