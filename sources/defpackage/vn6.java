package defpackage;

import java.util.Map;
public final class vn6 implements cu4 {
    public final xn6 a;

    public vn6(xn6 xn6Var) {
        this.a = xn6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        xn6 xn6Var = this.a;
        xn6Var.getClass();
        entry.getClass();
        return new un6(entry, xn6Var);
    }
}
