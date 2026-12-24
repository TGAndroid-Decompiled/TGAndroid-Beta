package defpackage;

import java.util.concurrent.Callable;
public final class vpf implements Callable {
    public final byte a;
    public final f2b b;

    public vpf(f2b f2bVar, byte b) {
        this.a = b;
        this.b = f2bVar;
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
