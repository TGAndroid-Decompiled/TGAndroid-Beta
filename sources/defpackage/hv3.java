package defpackage;

import java.util.concurrent.Executor;
public final class hv3 implements Executor {
    public static final hv3 b = new hv3((byte) 0);
    public static final hv3 c = new hv3((byte) 1);
    public static final hv3 d = new hv3((byte) 2);
    public static final hv3 e = new hv3((byte) 3);
    public final byte a;

    public hv3(byte b2) {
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
