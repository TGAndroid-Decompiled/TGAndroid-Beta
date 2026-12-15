package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class qg7 implements Consumer {
    public final oj7 a;
    public final long b;

    public qg7(oj7 oj7Var, long j) {
        this.a = oj7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        oj7 oj7Var = this.a;
        oj7Var.getClass();
        bm.f3(new he7(oj7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
