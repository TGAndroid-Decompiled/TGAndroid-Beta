package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class id7 implements Consumer {
    public final gg7 a;
    public final long b;

    public id7(gg7 gg7Var, long j) {
        this.a = gg7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        gg7 gg7Var = this.a;
        gg7Var.getClass();
        pm.h3(new za7(gg7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
