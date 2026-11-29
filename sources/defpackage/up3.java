package defpackage;

import java.util.concurrent.Executor;
public final class up3 implements Executor {
    public static final up3 b = new up3((byte) 0);
    public static final up3 c = new up3((byte) 1);
    public static final up3 d = new up3((byte) 2);
    public static final up3 e = new up3((byte) 3);
    public final byte a;

    public up3(byte b2) {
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
