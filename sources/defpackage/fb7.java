package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class fb7 implements Consumer {
    public final ce7 a;
    public final long b;

    public fb7(ce7 ce7Var, long j) {
        this.a = ce7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ce7 ce7Var = this.a;
        ce7Var.getClass();
        gl.d3(new w87(ce7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
