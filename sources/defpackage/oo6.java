package defpackage;

import java.util.Map;
public final class oo6 implements vu4 {
    public final qo6 a;

    public oo6(qo6 qo6Var) {
        this.a = qo6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        qo6 qo6Var = this.a;
        qo6Var.getClass();
        entry.getClass();
        return new no6(entry, qo6Var);
    }
}
