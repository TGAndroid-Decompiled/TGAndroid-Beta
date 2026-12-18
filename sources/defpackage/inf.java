package defpackage;

import java.util.concurrent.Callable;
public final class inf implements Callable {
    public final byte a;
    public final r0b b;

    public inf(r0b r0bVar, byte b) {
        this.a = b;
        this.b = r0bVar;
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
