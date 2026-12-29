package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class ih7 implements Consumer {
    public final mk7 a;
    public final long b;

    public ih7(mk7 mk7Var, long j) {
        this.a = mk7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        mk7 mk7Var = this.a;
        mk7Var.getClass();
        nm.h3(new cf7(mk7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
