package defpackage;

import java.util.concurrent.Callable;
public final class rai implements Callable {
    public final byte a;
    public final yla b;

    public rai(yla ylaVar, byte b) {
        this.a = b;
        this.b = ylaVar;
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
