package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class mmg extends AbstractSet {
    public final byte a;
    public final sp2 b;

    public mmg(sp2 sp2Var, byte b) {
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
                Map n = sp2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = sp2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = sp2Var.e;
                        objArr.getClass();
                        if (yli.a(objArr[x], entry.getValue())) {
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
                Map n = sp2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new bmg(sp2Var, (byte) 1);
            default:
                Map n2 = sp2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new bmg(sp2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map n = sp2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!sp2Var.t()) {
                        int w = sp2Var.w();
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
                        int a = vfi.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            sp2Var.r(a, w);
                            sp2Var.h--;
                            sp2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = sp2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (sp2Var.z(obj) != sp2.y) {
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
