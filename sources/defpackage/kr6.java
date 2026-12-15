package defpackage;

import java.util.Map;
public final class kr6 extends n3 {
    public final Map.Entry b;
    public final nr6 c;

    public kr6(Map.Entry entry, nr6 nr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = nr6Var;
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
