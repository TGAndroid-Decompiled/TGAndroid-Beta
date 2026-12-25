package defpackage;

import java.util.Map;
public final class ay6 implements k15 {
    public final cy6 a;

    public ay6(cy6 cy6Var) {
        this.a = cy6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        cy6 cy6Var = this.a;
        cy6Var.getClass();
        entry.getClass();
        return new zx6(entry, cy6Var);
    }
}
