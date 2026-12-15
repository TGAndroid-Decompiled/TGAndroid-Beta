package defpackage;

import java.util.Map;
public final class gr6 implements aw4 {
    public final ir6 a;

    public gr6(ir6 ir6Var) {
        this.a = ir6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ir6 ir6Var = this.a;
        ir6Var.getClass();
        entry.getClass();
        return new fr6(entry, ir6Var);
    }
}
