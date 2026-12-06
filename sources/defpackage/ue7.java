package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class ue7 implements Consumer {
    public final qh7 a;
    public final long b;

    public ue7(qh7 qh7Var, long j) {
        this.a = qh7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        qh7 qh7Var = this.a;
        qh7Var.getClass();
        ul.e3(new lc7(qh7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
