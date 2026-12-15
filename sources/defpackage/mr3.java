package defpackage;

import java.util.concurrent.Executor;
public final class mr3 implements Executor {
    public static final mr3 b = new mr3((byte) 0);
    public static final mr3 c = new mr3((byte) 1);
    public static final mr3 d = new mr3((byte) 2);
    public static final mr3 e = new mr3((byte) 3);
    public final byte a;

    public mr3(byte b2) {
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
