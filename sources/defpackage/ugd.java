package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class ugd extends AbstractSet {
    public final byte a;
    public final oq2 b;

    public ugd(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                oq2Var.clear();
                return;
            default:
                oq2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map m = oq2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = oq2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = oq2Var.e;
                        objArr.getClass();
                        if (vbf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return oq2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map m = oq2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new bgd(oq2Var, (byte) 1);
            default:
                Map m2 = oq2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new bgd(oq2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map m = oq2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!oq2Var.p()) {
                        int q = oq2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = oq2Var.b;
                        obj2.getClass();
                        int[] iArr = oq2Var.c;
                        iArr.getClass();
                        Object[] objArr = oq2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = oq2Var.e;
                        objArr2.getClass();
                        int a = u9f.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            oq2Var.o(a, q);
                            oq2Var.h--;
                            oq2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = oq2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (oq2Var.v(obj) != oq2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                return oq2Var.size();
            default:
                return oq2Var.size();
        }
    }
}
