package defpackage;

import java.util.Map;
public final class pm6 implements gt4 {
    public final rm6 a;

    public pm6(rm6 rm6Var) {
        this.a = rm6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        rm6 rm6Var = this.a;
        rm6Var.getClass();
        entry.getClass();
        return new om6(entry, rm6Var);
    }
}
