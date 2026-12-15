package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class kg7 implements Consumer {
    public final ij7 a;
    public final long b;

    public kg7(ij7 ij7Var, long j) {
        this.a = ij7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ij7 ij7Var = this.a;
        ij7Var.getClass();
        bm.f3(new be7(ij7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
