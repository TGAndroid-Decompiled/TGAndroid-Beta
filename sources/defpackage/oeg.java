package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class oeg extends udg {
    public final transient idg r;
    public final transient Object[] s;
    public final transient int w;

    public oeg(idg idgVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = idgVar;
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
        ucg ucgVar = this.n;
        if (ucgVar == null) {
            ucgVar = new keg(this);
            this.n = ucgVar;
        }
        return ucgVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        ucg ucgVar = this.n;
        if (ucgVar == null) {
            ucgVar = new keg(this);
            this.n = ucgVar;
        }
        return ucgVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
