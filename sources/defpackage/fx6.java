package defpackage;

import java.util.Map;
public final class fx6 implements h05 {
    public final hx6 a;

    public fx6(hx6 hx6Var) {
        this.a = hx6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        hx6 hx6Var = this.a;
        hx6Var.getClass();
        entry.getClass();
        return new ex6(entry, hx6Var);
    }
}
