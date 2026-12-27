package defpackage;

import java.util.Map;
public final class iy6 implements g15 {
    public final ky6 a;

    public iy6(ky6 ky6Var) {
        this.a = ky6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ky6 ky6Var = this.a;
        ky6Var.getClass();
        entry.getClass();
        return new hy6(entry, ky6Var);
    }
}
