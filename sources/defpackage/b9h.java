package defpackage;

import java.util.concurrent.Callable;
public final class b9h implements Callable {
    public final byte a;
    public final x1b b;

    public b9h(x1b x1bVar, byte b) {
        this.a = b;
        this.b = x1bVar;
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
