package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class kgd extends AbstractSet {
    public final byte a;
    public final up2 b;

    public kgd(up2 up2Var, byte b) {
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
                Map n = up2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = up2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = up2Var.e;
                        objArr.getClass();
                        if (qbf.a(objArr[x], entry.getValue())) {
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
                Map n = up2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new zfd(up2Var, (byte) 1);
            default:
                Map n2 = up2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new zfd(up2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map n = up2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!up2Var.t()) {
                        int w = up2Var.w();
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
                        int a = d7f.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            up2Var.r(a, w);
                            up2Var.h--;
                            up2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = up2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (up2Var.z(obj) != up2.y) {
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
