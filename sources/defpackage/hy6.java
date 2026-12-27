package defpackage;

import java.util.Map;
public final class hy6 extends n3 {
    public final Map.Entry b;
    public final ky6 c;

    public hy6(Map.Entry entry, ky6 ky6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ky6Var;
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
