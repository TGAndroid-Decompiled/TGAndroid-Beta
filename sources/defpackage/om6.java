package defpackage;

import java.util.Map;
public final class om6 extends n3 {
    public final Map.Entry b;
    public final rm6 c;

    public om6(Map.Entry entry, rm6 rm6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = rm6Var;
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
