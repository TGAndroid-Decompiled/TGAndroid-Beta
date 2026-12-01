package defpackage;

import java.util.Map;
public final class un6 extends n3 {
    public final Map.Entry b;
    public final xn6 c;

    public un6(Map.Entry entry, xn6 xn6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = xn6Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.d(entry.getKey(), entry.getValue());
    }
}
