package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class uld extends AbstractSet {
    public final byte a;
    public final cr2 b;

    public uld(cr2 cr2Var, byte b) {
        this.a = b;
        this.b = cr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                cr2Var.clear();
                return;
            default:
                cr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map n = cr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = cr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = cr2Var.e;
                        objArr.getClass();
                        if (hhf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return cr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map n = cr2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new jld(cr2Var, (byte) 1);
            default:
                Map n2 = cr2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new jld(cr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map n = cr2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!cr2Var.t()) {
                        int w = cr2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = cr2Var.b;
                        obj2.getClass();
                        int[] iArr = cr2Var.c;
                        iArr.getClass();
                        Object[] objArr = cr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = cr2Var.e;
                        objArr2.getClass();
                        int a = scf.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            cr2Var.r(a, w);
                            cr2Var.h--;
                            cr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = cr2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (cr2Var.z(obj) != cr2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                return cr2Var.size();
            default:
                return cr2Var.size();
        }
    }
}
