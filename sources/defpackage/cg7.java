package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class cg7 implements Consumer {
    public final gj7 a;
    public final long b;

    public cg7(gj7 gj7Var, long j) {
        this.a = gj7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        gj7 gj7Var = this.a;
        gj7Var.getClass();
        nm.h3(new vd7(gj7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
