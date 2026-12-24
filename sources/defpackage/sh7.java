package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class sh7 implements Consumer {
    public final pk7 a;
    public final long b;

    public sh7(pk7 pk7Var, long j) {
        this.a = pk7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        pk7 pk7Var = this.a;
        pk7Var.getClass();
        bm.g3(new if7(pk7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
