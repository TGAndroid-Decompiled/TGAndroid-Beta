package defpackage;

import java.util.concurrent.Callable;
public final class r8f implements Callable {
    public final byte a;
    public final apa b;

    public r8f(apa apaVar, byte b) {
        this.a = b;
        this.b = apaVar;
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
