package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class ae7 implements Consumer {
    public final yg7 a;
    public final long b;

    public ae7(yg7 yg7Var, long j) {
        this.a = yg7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        yg7 yg7Var = this.a;
        yg7Var.getClass();
        ol.d3(new rb7(yg7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
