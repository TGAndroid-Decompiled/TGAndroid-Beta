package defpackage;

import java.util.LinkedHashMap;
public final class am7 extends o23 {
    public am7(o23 o23Var) {
        super((byte) 0);
        o23Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) o23Var.a);
    }

    @Override
    public final Object b(n23 n23Var) {
        return ((LinkedHashMap) this.a).get(n23Var);
    }

    public am7() {
        this(m23.b);
    }
}
