package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class cbg extends AbstractSet {
    public final byte a;
    public final hr2 b;

    public cbg(hr2 hr2Var, byte b) {
        this.a = b;
        this.b = hr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                hr2Var.clear();
                return;
            default:
                hr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map n = hr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = hr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = hr2Var.e;
                        objArr.getClass();
                        if (b9i.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return hr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map n = hr2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new sag(hr2Var, (byte) 1);
            default:
                Map n2 = hr2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new sag(hr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map n = hr2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!hr2Var.t()) {
                        int w = hr2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = hr2Var.b;
                        obj2.getClass();
                        int[] iArr = hr2Var.c;
                        iArr.getClass();
                        Object[] objArr = hr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = hr2Var.e;
                        objArr2.getClass();
                        int a = p3i.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            hr2Var.r(a, w);
                            hr2Var.h--;
                            hr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = hr2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (hr2Var.z(obj) != hr2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                return hr2Var.size();
            default:
                return hr2Var.size();
        }
    }
}
