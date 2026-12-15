package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class pxd extends avd {
    public final wxd c;

    public pxd(wxd wxdVar) {
        this.c = wxdVar;
    }

    @Override
    public final Object get(int i) {
        wxd wxdVar = this.c;
        igf.a(i, wxdVar.e);
        Object[] objArr = wxdVar.d;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final int size() {
        return this.c.e;
    }
}
