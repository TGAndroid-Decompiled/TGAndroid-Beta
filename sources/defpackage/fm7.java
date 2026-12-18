package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class fm7 implements Consumer {
    public final ep7 a;
    public final long b;

    public fm7(ep7 ep7Var, long j) {
        this.a = ep7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ep7 ep7Var = this.a;
        ep7Var.getClass();
        cm.f3(new xj7(ep7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
