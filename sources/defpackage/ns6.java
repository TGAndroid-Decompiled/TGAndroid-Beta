package defpackage;

import java.util.Map;
public final class ns6 implements kw4 {
    public final ps6 a;

    public ns6(ps6 ps6Var) {
        this.a = ps6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ps6 ps6Var = this.a;
        ps6Var.getClass();
        entry.getClass();
        return new ms6(entry, ps6Var);
    }
}
