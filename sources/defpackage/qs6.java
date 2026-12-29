package defpackage;

import java.util.Map;
public final class qs6 extends n3 {
    public final Map.Entry b;
    public final ts6 c;

    public qs6(Map.Entry entry, ts6 ts6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ts6Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.m(entry.getKey(), entry.getValue());
    }
}
