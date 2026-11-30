package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class hc7 implements Consumer {
    public final ef7 a;
    public final long b;

    public hc7(ef7 ef7Var, long j) {
        this.a = ef7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ef7 ef7Var = this.a;
        ef7Var.getClass();
        hl.d3(new y97(ef7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
