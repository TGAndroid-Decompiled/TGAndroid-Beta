package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class ced extends AbstractSet {
    public final byte a;
    public final up2 b;

    public ced(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.clear();
                return;
            default:
                up2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map m = up2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = up2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = up2Var.e;
                        objArr.getClass();
                        if (c9f.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return up2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map m = up2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new jdd(up2Var, (byte) 1);
            default:
                Map m2 = up2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new jdd(up2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map m = up2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!up2Var.p()) {
                        int q = up2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = up2Var.b;
                        obj2.getClass();
                        int[] iArr = up2Var.c;
                        iArr.getClass();
                        Object[] objArr = up2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = up2Var.e;
                        objArr2.getClass();
                        int a = b7f.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            up2Var.o(a, q);
                            up2Var.h--;
                            up2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = up2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (up2Var.v(obj) != up2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                return up2Var.size();
            default:
                return up2Var.size();
        }
    }
}
