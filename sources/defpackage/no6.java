package defpackage;

import java.util.Map;
public final class no6 extends n3 {
    public final Map.Entry b;
    public final qo6 c;

    public no6(Map.Entry entry, qo6 qo6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = qo6Var;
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
