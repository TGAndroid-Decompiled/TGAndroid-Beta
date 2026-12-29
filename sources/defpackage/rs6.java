package defpackage;

import java.util.Map;
public final class rs6 implements hx4 {
    public final ts6 a;

    public rs6(ts6 ts6Var) {
        this.a = ts6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ts6 ts6Var = this.a;
        ts6Var.getClass();
        entry.getClass();
        return new qs6(entry, ts6Var);
    }
}
