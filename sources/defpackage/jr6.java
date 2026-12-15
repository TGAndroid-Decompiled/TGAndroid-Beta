package defpackage;

import java.util.Map;
public final class jr6 implements dw4 {
    public final lr6 a;

    public jr6(lr6 lr6Var) {
        this.a = lr6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        lr6 lr6Var = this.a;
        lr6Var.getClass();
        entry.getClass();
        return new ir6(entry, lr6Var);
    }
}
