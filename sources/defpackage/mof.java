package defpackage;

import java.util.concurrent.Callable;
public final class mof implements Callable {
    public final byte a;
    public final f1b b;

    public mof(f1b f1bVar, byte b) {
        this.a = b;
        this.b = f1bVar;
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
