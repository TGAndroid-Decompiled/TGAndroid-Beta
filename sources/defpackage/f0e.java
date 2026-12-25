package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class f0e extends AbstractSet {
    public final byte a;
    public final cu2 b;

    public f0e(cu2 cu2Var, byte b) {
        this.a = b;
        this.b = cu2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                cu2Var.clear();
                return;
            default:
                cu2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map n = cu2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = cu2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = cu2Var.e;
                        objArr.getClass();
                        if (nxf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return cu2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map n = cu2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new vzd(cu2Var, (byte) 1);
            default:
                Map n2 = cu2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new vzd(cu2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map n = cu2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!cu2Var.t()) {
                        int w = cu2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = cu2Var.b;
                        obj2.getClass();
                        int[] iArr = cu2Var.c;
                        iArr.getClass();
                        Object[] objArr = cu2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = cu2Var.e;
                        objArr2.getClass();
                        int a = asf.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            cu2Var.r(a, w);
                            cu2Var.h--;
                            cu2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = cu2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (cu2Var.z(obj) != cu2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                return cu2Var.size();
            default:
                return cu2Var.size();
        }
    }
}
