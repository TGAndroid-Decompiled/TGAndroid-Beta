package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class fmd extends AbstractSet {
    public final byte a;
    public final wr2 b;

    public fmd(wr2 wr2Var, byte b) {
        this.a = b;
        this.b = wr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                wr2Var.clear();
                return;
            default:
                wr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map m = wr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = wr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = wr2Var.e;
                        objArr.getClass();
                        if (lhf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map m = wr2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new mld(wr2Var, (byte) 1);
            default:
                Map m2 = wr2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new mld(wr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map m = wr2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!wr2Var.p()) {
                        int q = wr2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = wr2Var.b;
                        obj2.getClass();
                        int[] iArr = wr2Var.c;
                        iArr.getClass();
                        Object[] objArr = wr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = wr2Var.e;
                        objArr2.getClass();
                        int a = lff.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            wr2Var.o(a, q);
                            wr2Var.h--;
                            wr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = wr2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (wr2Var.v(obj) != wr2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                return wr2Var.size();
            default:
                return wr2Var.size();
        }
    }
}
