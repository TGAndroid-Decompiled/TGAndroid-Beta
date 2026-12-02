package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class be7 implements Consumer {
    public final zg7 a;
    public final long b;

    public be7(zg7 zg7Var, long j) {
        this.a = zg7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        zg7 zg7Var = this.a;
        zg7Var.getClass();
        ol.d3(new sb7(zg7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
