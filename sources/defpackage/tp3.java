package defpackage;

import java.util.concurrent.Executor;
public final class tp3 implements Executor {
    public static final tp3 b = new tp3((byte) 0);
    public static final tp3 c = new tp3((byte) 1);
    public static final tp3 d = new tp3((byte) 2);
    public static final tp3 e = new tp3((byte) 3);
    public final byte a;

    public tp3(byte b2) {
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
