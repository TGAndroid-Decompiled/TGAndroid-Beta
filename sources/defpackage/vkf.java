package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class vkf extends AbstractSet {
    public final byte a;
    public final wt2 b;

    public vkf(wt2 wt2Var, byte b) {
        this.a = b;
        this.b = wt2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                wt2Var.clear();
                return;
            default:
                wt2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map n = wt2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = wt2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = wt2Var.e;
                        objArr.getClass();
                        if (gih.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wt2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map n = wt2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new lkf(wt2Var, (byte) 1);
            default:
                Map n2 = wt2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new lkf(wt2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map n = wt2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!wt2Var.t()) {
                        int w = wt2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = wt2Var.b;
                        obj2.getClass();
                        int[] iArr = wt2Var.c;
                        iArr.getClass();
                        Object[] objArr = wt2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = wt2Var.e;
                        objArr2.getClass();
                        int a = uch.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            wt2Var.r(a, w);
                            wt2Var.h--;
                            wt2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = wt2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (wt2Var.z(obj) != wt2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                return wt2Var.size();
            default:
                return wt2Var.size();
        }
    }
}
