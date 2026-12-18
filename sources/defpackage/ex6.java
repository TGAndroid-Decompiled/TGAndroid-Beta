package defpackage;

import java.util.Map;
public final class ex6 extends n3 {
    public final Map.Entry b;
    public final hx6 c;

    public ex6(Map.Entry entry, hx6 hx6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = hx6Var;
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
