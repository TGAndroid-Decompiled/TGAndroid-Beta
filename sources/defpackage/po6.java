package defpackage;

import java.util.Map;
public final class po6 implements wu4 {
    public final ro6 a;

    public po6(ro6 ro6Var) {
        this.a = ro6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ro6 ro6Var = this.a;
        ro6Var.getClass();
        entry.getClass();
        return new oo6(entry, ro6Var);
    }
}
