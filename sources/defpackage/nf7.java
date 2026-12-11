package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class nf7 implements Consumer {
    public final li7 a;
    public final long b;

    public nf7(li7 li7Var, long j) {
        this.a = li7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        li7 li7Var = this.a;
        li7Var.getClass();
        am.f3(new ed7(li7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
