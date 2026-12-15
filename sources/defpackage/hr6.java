package defpackage;

import java.util.Map;
public final class hr6 extends n3 {
    public final Map.Entry b;
    public final kr6 c;

    public hr6(Map.Entry entry, kr6 kr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = kr6Var;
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
