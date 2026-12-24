package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class o1e extends AbstractSet {
    public final byte a;
    public final eu2 b;

    public o1e(eu2 eu2Var, byte b) {
        this.a = b;
        this.b = eu2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                eu2Var.clear();
                return;
            default:
                eu2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map n = eu2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = eu2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = eu2Var.e;
                        objArr.getClass();
                        if (tyf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return eu2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map n = eu2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new e1e(eu2Var, (byte) 1);
            default:
                Map n2 = eu2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new e1e(eu2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map n = eu2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!eu2Var.t()) {
                        int w = eu2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = eu2Var.b;
                        obj2.getClass();
                        int[] iArr = eu2Var.c;
                        iArr.getClass();
                        Object[] objArr = eu2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = eu2Var.e;
                        objArr2.getClass();
                        int a = itf.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            eu2Var.r(a, w);
                            eu2Var.h--;
                            eu2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = eu2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (eu2Var.z(obj) != eu2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                return eu2Var.size();
            default:
                return eu2Var.size();
        }
    }
}
