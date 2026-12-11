package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class jje extends fie {
    public final transient vkd s;
    public final transient Object[] w;
    public final transient int x;

    public jje(vkd vkdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = vkdVar;
        this.w = objArr;
        this.x = i;
    }

    public final jhe A() {
        return new dje(this);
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
        jhe jheVar = this.n;
        if (jheVar == null) {
            jheVar = A();
            this.n = jheVar;
        }
        return jheVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        jhe jheVar = this.n;
        if (jheVar == null) {
            jheVar = A();
            this.n = jheVar;
        }
        return jheVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
