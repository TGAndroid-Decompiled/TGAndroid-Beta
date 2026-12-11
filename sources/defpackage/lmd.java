package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class lmd extends AbstractSet {
    public final byte a;
    public final kr2 b;

    public lmd(kr2 kr2Var, byte b) {
        this.a = b;
        this.b = kr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                kr2Var.clear();
                return;
            default:
                kr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map n = kr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = kr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = kr2Var.e;
                        objArr.getClass();
                        if (aif.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return kr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map n = kr2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new amd(kr2Var, (byte) 1);
            default:
                Map n2 = kr2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new amd(kr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map n = kr2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!kr2Var.t()) {
                        int w = kr2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = kr2Var.b;
                        obj2.getClass();
                        int[] iArr = kr2Var.c;
                        iArr.getClass();
                        Object[] objArr = kr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = kr2Var.e;
                        objArr2.getClass();
                        int a = vdf.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            kr2Var.r(a, w);
                            kr2Var.h--;
                            kr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = kr2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (kr2Var.z(obj) != kr2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                return kr2Var.size();
            default:
                return kr2Var.size();
        }
    }
}
