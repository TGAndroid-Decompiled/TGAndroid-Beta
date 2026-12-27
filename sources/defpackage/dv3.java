package defpackage;

import java.util.concurrent.Executor;
public final class dv3 implements Executor {
    public static final dv3 b = new dv3((byte) 0);
    public static final dv3 c = new dv3((byte) 1);
    public static final dv3 d = new dv3((byte) 2);
    public static final dv3 e = new dv3((byte) 3);
    public final byte a;

    public dv3(byte b2) {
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
