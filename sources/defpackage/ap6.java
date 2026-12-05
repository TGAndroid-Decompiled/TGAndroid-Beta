package defpackage;

import java.util.Map;
public final class ap6 implements fv4 {
    public final cp6 a;

    public ap6(cp6 cp6Var) {
        this.a = cp6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        entry.getClass();
        return new zo6(entry, cp6Var);
    }
}
