package defpackage;

import java.util.Map;
public final class mq6 extends n3 {
    public final Map.Entry b;
    public final pq6 c;

    public mq6(Map.Entry entry, pq6 pq6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = pq6Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.c(entry.getKey(), entry.getValue());
    }
}
