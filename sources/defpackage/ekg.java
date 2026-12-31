package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class ekg extends AbstractSet {
    public final byte a;
    public final sp2 b;

    public ekg(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                sp2Var.clear();
                return;
            default:
                sp2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map m = sp2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = sp2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = sp2Var.e;
                        objArr.getClass();
                        if (rji.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return sp2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map m = sp2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new ojg(sp2Var, (byte) 1);
            default:
                Map m2 = sp2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new ojg(sp2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map m = sp2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!sp2Var.p()) {
                        int q = sp2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = sp2Var.b;
                        obj2.getClass();
                        int[] iArr = sp2Var.c;
                        iArr.getClass();
                        Object[] objArr = sp2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = sp2Var.e;
                        objArr2.getClass();
                        int a = tfi.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            sp2Var.o(a, q);
                            sp2Var.h--;
                            sp2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = sp2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (sp2Var.v(obj) != sp2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                return sp2Var.size();
            default:
                return sp2Var.size();
        }
    }
}
