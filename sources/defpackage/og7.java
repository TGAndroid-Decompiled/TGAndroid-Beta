package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class og7 implements Consumer {
    public final mj7 a;
    public final long b;

    public og7(mj7 mj7Var, long j) {
        this.a = mj7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        mj7 mj7Var = this.a;
        mj7Var.getClass();
        bm.f3(new fe7(mj7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
