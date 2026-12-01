package defpackage;

import java.util.Map;
public final class vn6 extends n3 {
    public final Map.Entry b;
    public final yn6 c;

    public vn6(Map.Entry entry, yn6 yn6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = yn6Var;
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
