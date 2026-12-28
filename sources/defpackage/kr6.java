package defpackage;

import java.util.Map;
public final class kr6 implements gx4 {
    public final mr6 a;

    public kr6(mr6 mr6Var) {
        this.a = mr6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        mr6 mr6Var = this.a;
        mr6Var.getClass();
        entry.getClass();
        return new jr6(entry, mr6Var);
    }
}
