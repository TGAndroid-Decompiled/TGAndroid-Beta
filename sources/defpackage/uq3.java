package defpackage;

import java.util.concurrent.Executor;
public final class uq3 implements Executor {
    public static final uq3 b = new uq3((byte) 0);
    public static final uq3 c = new uq3((byte) 1);
    public static final uq3 d = new uq3((byte) 2);
    public static final uq3 e = new uq3((byte) 3);
    public final byte a;

    public uq3(byte b2) {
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
