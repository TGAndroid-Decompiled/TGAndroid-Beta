package defpackage;

import java.util.Map;
public final class lq6 extends n3 {
    public final Map.Entry b;
    public final oq6 c;

    public lq6(Map.Entry entry, oq6 oq6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = oq6Var;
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
