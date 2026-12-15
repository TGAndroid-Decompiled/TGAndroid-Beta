package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class ng7 implements Consumer {
    public final lj7 a;
    public final long b;

    public ng7(lj7 lj7Var, long j) {
        this.a = lj7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        lj7 lj7Var = this.a;
        lj7Var.getClass();
        bm.f3(new ee7(lj7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
