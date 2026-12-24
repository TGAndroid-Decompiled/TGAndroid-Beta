package defpackage;

import java.util.Map;
public final class py6 implements m15 {
    public final ry6 a;

    public py6(ry6 ry6Var) {
        this.a = ry6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ry6 ry6Var = this.a;
        ry6Var.getClass();
        entry.getClass();
        return new oy6(entry, ry6Var);
    }
}
