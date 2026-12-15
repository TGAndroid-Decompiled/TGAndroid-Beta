package defpackage;

import java.util.Map;
public final class lr6 implements fw4 {
    public final nr6 a;

    public lr6(nr6 nr6Var) {
        this.a = nr6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        nr6 nr6Var = this.a;
        nr6Var.getClass();
        entry.getClass();
        return new kr6(entry, nr6Var);
    }
}
