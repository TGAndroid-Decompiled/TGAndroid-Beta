package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class id7 implements Consumer {
    public final fg7 a;
    public final long b;

    public id7(fg7 fg7Var, long j) {
        this.a = fg7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        fg7 fg7Var = this.a;
        fg7Var.getClass();
        gl.d3(new za7(fg7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
