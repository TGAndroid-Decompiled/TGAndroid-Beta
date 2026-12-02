package defpackage;

import java.util.Map;
public final class oo6 extends n3 {
    public final Map.Entry b;
    public final ro6 c;

    public oo6(Map.Entry entry, ro6 ro6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ro6Var;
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
