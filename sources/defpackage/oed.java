package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class oed extends AbstractSet {
    public final byte a;
    public final rq2 b;

    public oed(rq2 rq2Var, byte b) {
        this.a = b;
        this.b = rq2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                rq2Var.clear();
                return;
            default:
                rq2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map m = rq2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = rq2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = rq2Var.e;
                        objArr.getClass();
                        if (o9f.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return rq2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map m = rq2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new vdd(rq2Var, (byte) 1);
            default:
                Map m2 = rq2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new vdd(rq2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map m = rq2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!rq2Var.p()) {
                        int q = rq2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = rq2Var.b;
                        obj2.getClass();
                        int[] iArr = rq2Var.c;
                        iArr.getClass();
                        Object[] objArr = rq2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = rq2Var.e;
                        objArr2.getClass();
                        int a = n7f.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            rq2Var.o(a, q);
                            rq2Var.h--;
                            rq2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = rq2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (rq2Var.v(obj) != rq2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                return rq2Var.size();
            default:
                return rq2Var.size();
        }
    }
}
