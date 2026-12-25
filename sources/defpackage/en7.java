package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class en7 implements Consumer {
    public final cq7 a;
    public final long b;

    public en7(cq7 cq7Var, long j) {
        this.a = cq7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        cq7 cq7Var = this.a;
        cq7Var.getClass();
        cn.g3(new tk7(cq7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
