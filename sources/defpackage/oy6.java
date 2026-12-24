package defpackage;

import java.util.Map;
public final class oy6 extends n3 {
    public final Map.Entry b;
    public final ry6 c;

    public oy6(Map.Entry entry, ry6 ry6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ry6Var;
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
