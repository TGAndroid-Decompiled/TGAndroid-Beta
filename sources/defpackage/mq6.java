package defpackage;

import java.util.Map;
public final class mq6 implements nv4 {
    public final oq6 a;

    public mq6(oq6 oq6Var) {
        this.a = oq6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        oq6 oq6Var = this.a;
        oq6Var.getClass();
        entry.getClass();
        return new lq6(entry, oq6Var);
    }
}
