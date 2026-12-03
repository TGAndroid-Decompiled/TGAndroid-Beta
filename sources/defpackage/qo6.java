package defpackage;

import java.util.Map;
public final class qo6 implements xu4 {
    public final so6 a;

    public qo6(so6 so6Var) {
        this.a = so6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        so6 so6Var = this.a;
        so6Var.getClass();
        entry.getClass();
        return new po6(entry, so6Var);
    }
}
