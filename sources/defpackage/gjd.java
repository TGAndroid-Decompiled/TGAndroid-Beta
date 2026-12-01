package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class gjd extends AbstractSet {
    public final byte a;
    public final oq2 b;

    public gjd(oq2 oq2Var, byte b) {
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
                Map n = oq2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = oq2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = oq2Var.e;
                        objArr.getClass();
                        if (pef.a(objArr[x], entry.getValue())) {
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
                Map n = oq2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new vid(oq2Var, (byte) 1);
            default:
                Map n2 = oq2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new vid(oq2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map n = oq2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!oq2Var.t()) {
                        int w = oq2Var.w();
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
                        int a = baf.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            oq2Var.r(a, w);
                            oq2Var.h--;
                            oq2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = oq2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (oq2Var.z(obj) != oq2.y) {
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
