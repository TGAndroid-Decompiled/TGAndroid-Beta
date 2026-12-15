package defpackage;

import java.util.Map;
public final class ir6 implements cw4 {
    public final kr6 a;

    public ir6(kr6 kr6Var) {
        this.a = kr6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        kr6 kr6Var = this.a;
        kr6Var.getClass();
        entry.getClass();
        return new hr6(entry, kr6Var);
    }
}
