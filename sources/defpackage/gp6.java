package defpackage;

import java.util.Map;
public final class gp6 implements kv4 {
    public final ip6 a;

    public gp6(ip6 ip6Var) {
        this.a = ip6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ip6 ip6Var = this.a;
        ip6Var.getClass();
        entry.getClass();
        return new fp6(entry, ip6Var);
    }
}
