package defpackage;

import java.util.Map;
public final class fp6 extends n3 {
    public final Map.Entry b;
    public final ip6 c;

    public fp6(Map.Entry entry, ip6 ip6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ip6Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.i(entry.getKey(), entry.getValue());
    }
}
