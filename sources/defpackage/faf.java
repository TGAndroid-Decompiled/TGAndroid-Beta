package defpackage;

import java.util.concurrent.Callable;
public final class faf implements Callable {
    public final byte a;
    public final hqa b;

    public faf(hqa hqaVar, byte b) {
        this.a = b;
        this.b = hqaVar;
    }

    @Override
    public final Object call() {
        switch (this.a) {
            case 0:
                return this.b.a();
            case 1:
                return this.b.a();
            case 2:
                return this.b.a();
            case 3:
                return this.b.a();
            default:
                return this.b.a();
        }
    }
}
