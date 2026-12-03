package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class ee7 implements Consumer {
    public final ah7 a;
    public final long b;

    public ee7(ah7 ah7Var, long j) {
        this.a = ah7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ah7 ah7Var = this.a;
        ah7Var.getClass();
        pl.e3(new sb7(ah7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
