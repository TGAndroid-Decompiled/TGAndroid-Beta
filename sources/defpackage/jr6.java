package defpackage;

import java.util.Map;
public final class jr6 extends n3 {
    public final Map.Entry b;
    public final mr6 c;

    public jr6(Map.Entry entry, mr6 mr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = mr6Var;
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
