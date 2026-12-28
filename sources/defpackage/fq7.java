package defpackage;

import java.util.LinkedHashMap;
public final class fq7 extends z33 {
    public fq7(z33 z33Var) {
        super((byte) 0);
        z33Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) z33Var.a);
    }

    @Override
    public final Object b(y33 y33Var) {
        return ((LinkedHashMap) this.a).get(y33Var);
    }

    public fq7() {
        this(x33.b);
    }
}
