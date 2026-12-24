package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class hzd extends AbstractSet {
    public final byte a;
    public final eu2 b;

    public hzd(eu2 eu2Var, byte b) {
        this.a = b;
        this.b = eu2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                eu2Var.clear();
                return;
            default:
                eu2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map m = eu2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = eu2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = eu2Var.e;
                        objArr.getClass();
                        if (ruf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return eu2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map m = eu2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new ryd(eu2Var, (byte) 1);
            default:
                Map m2 = eu2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new ryd(eu2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map m = eu2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!eu2Var.p()) {
                        int q = eu2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = eu2Var.b;
                        obj2.getClass();
                        int[] iArr = eu2Var.c;
                        iArr.getClass();
                        Object[] objArr = eu2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = eu2Var.e;
                        objArr2.getClass();
                        int a = gtf.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            eu2Var.o(a, q);
                            eu2Var.h--;
                            eu2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = eu2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (eu2Var.v(obj) != eu2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                return eu2Var.size();
            default:
                return eu2Var.size();
        }
    }
}
