package defpackage;

import java.io.Serializable;
public final class kpg extends o3 implements Serializable {
    public final Object b;
    public final n3 c;

    public kpg(Object obj, n3 n3Var) {
        super((byte) 1, false);
        this.b = obj;
        this.c = n3Var;
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        return this.c;
    }

    @Override
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
