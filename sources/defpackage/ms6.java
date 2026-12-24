package defpackage;

import java.util.Map;
public final class ms6 extends n3 {
    public final Map.Entry b;
    public final ps6 c;

    public ms6(Map.Entry entry, ps6 ps6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ps6Var;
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
