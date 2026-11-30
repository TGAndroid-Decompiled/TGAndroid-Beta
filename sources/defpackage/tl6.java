package defpackage;

import java.util.Map;
public final class tl6 extends n3 {
    public final Map.Entry b;
    public final wl6 c;

    public tl6(Map.Entry entry, wl6 wl6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = wl6Var;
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
