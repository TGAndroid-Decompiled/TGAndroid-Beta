package defpackage;

import java.util.concurrent.Executor;
public final class oq3 implements Executor {
    public static final oq3 b = new oq3((byte) 0);
    public static final oq3 c = new oq3((byte) 1);
    public static final oq3 d = new oq3((byte) 2);
    public static final oq3 e = new oq3((byte) 3);
    public final byte a;

    public oq3(byte b2) {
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
