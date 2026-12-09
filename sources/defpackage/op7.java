package defpackage;

import java.util.LinkedHashMap;
public final class op7 extends m43 {
    public op7(m43 m43Var) {
        super((byte) 0);
        m43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) m43Var.a);
    }

    @Override
    public final Object b(l43 l43Var) {
        return ((LinkedHashMap) this.a).get(l43Var);
    }

    public op7() {
        this(k43.b);
    }
}
