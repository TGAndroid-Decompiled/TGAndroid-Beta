package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class cc7 implements Consumer {
    public final ye7 a;
    public final long b;

    public cc7(ye7 ye7Var, long j) {
        this.a = ye7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ye7 ye7Var = this.a;
        ye7Var.getClass();
        hm.c3(new s97(ye7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
