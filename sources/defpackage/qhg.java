package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class qhg extends mgg {
    public final transient hjf s;
    public final transient Object[] w;
    public final transient int x;

    public qhg(hjf hjfVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = hjfVar;
        this.w = objArr;
        this.x = i;
    }

    public final qfg A() {
        return new khg(this);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        qfg qfgVar = this.n;
        if (qfgVar == null) {
            qfgVar = A();
            this.n = qfgVar;
        }
        return qfgVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        qfg qfgVar = this.n;
        if (qfgVar == null) {
            qfgVar = A();
            this.n = qfgVar;
        }
        return qfgVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
