package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class pe7 implements Consumer {
    public final kh7 a;
    public final long b;

    public pe7(kh7 kh7Var, long j) {
        this.a = kh7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        kh7 kh7Var = this.a;
        kh7Var.getClass();
        pl.e3(new dc7(kh7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
