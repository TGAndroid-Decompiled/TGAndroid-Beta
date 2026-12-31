package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class dmg extends jlg {
    public final transient xkg r;
    public final transient Object[] s;
    public final transient int w;

    public dmg(xkg xkgVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = xkgVar;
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
        jkg jkgVar = this.n;
        if (jkgVar == null) {
            jkgVar = new zlg(this);
            this.n = jkgVar;
        }
        return jkgVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        jkg jkgVar = this.n;
        if (jkgVar == null) {
            jkgVar = new zlg(this);
            this.n = jkgVar;
        }
        return jkgVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
