package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class syd extends yxd {
    public final transient mxd r;
    public final transient Object[] s;
    public final transient int w;

    public syd(mxd mxdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = mxdVar;
        this.s = objArr;
        this.w = i;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        ywd ywdVar = this.n;
        if (ywdVar == null) {
            ywdVar = new oyd(this);
            this.n = ywdVar;
        }
        return ywdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        ywd ywdVar = this.n;
        if (ywdVar == null) {
            ywdVar = new oyd(this);
            this.n = ywdVar;
        }
        return ywdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
