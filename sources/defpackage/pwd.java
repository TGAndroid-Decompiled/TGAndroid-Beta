package defpackage;

import java.util.AbstractMap;
public final class pwd extends nvd {
    public final vwd r;

    public pwd(vwd vwdVar) {
        super((byte) 4);
        this.r = vwdVar;
    }

    @Override
    public final Object get(int i) {
        dxd dxdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(dxdVar.c.x.get(i), dxdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
