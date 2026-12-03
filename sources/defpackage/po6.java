package defpackage;

import java.util.Map;
public final class po6 extends n3 {
    public final Map.Entry b;
    public final so6 c;

    public po6(Map.Entry entry, so6 so6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = so6Var;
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
