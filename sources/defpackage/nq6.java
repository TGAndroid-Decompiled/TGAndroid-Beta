package defpackage;

import java.util.Map;
public final class nq6 implements pv4 {
    public final pq6 a;

    public nq6(pq6 pq6Var) {
        this.a = pq6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        pq6 pq6Var = this.a;
        pq6Var.getClass();
        entry.getClass();
        return new mq6(entry, pq6Var);
    }
}
