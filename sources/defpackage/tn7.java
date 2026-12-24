package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class tn7 implements Consumer {
    public final pq7 a;
    public final long b;

    public tn7(pq7 pq7Var, long j) {
        this.a = pq7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        pq7 pq7Var = this.a;
        pq7Var.getClass();
        cn.g3(new jl7(pq7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
