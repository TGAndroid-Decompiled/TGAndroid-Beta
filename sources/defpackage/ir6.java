package defpackage;

import java.util.Map;
public final class ir6 extends n3 {
    public final Map.Entry b;
    public final lr6 c;

    public ir6(Map.Entry entry, lr6 lr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = lr6Var;
    }

    @Override
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.e(entry.getKey(), entry.getValue());
    }
}
