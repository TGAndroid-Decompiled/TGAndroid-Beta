package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class nn7 implements Consumer {
    public final kq7 a;
    public final long b;

    public nn7(kq7 kq7Var, long j) {
        this.a = kq7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        kq7 kq7Var = this.a;
        kq7Var.getClass();
        an.h3(new xk7(kq7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
