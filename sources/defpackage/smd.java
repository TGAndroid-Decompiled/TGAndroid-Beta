package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class smd extends AbstractSet {
    public final byte a;
    public final lr2 b;

    public smd(lr2 lr2Var, byte b) {
        this.a = b;
        this.b = lr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                lr2Var.clear();
                return;
            default:
                lr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map n = lr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = lr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = lr2Var.e;
                        objArr.getClass();
                        if (iif.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return lr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map n = lr2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new hmd(lr2Var, (byte) 1);
            default:
                Map n2 = lr2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new hmd(lr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map n = lr2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!lr2Var.t()) {
                        int w = lr2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = lr2Var.b;
                        obj2.getClass();
                        int[] iArr = lr2Var.c;
                        iArr.getClass();
                        Object[] objArr = lr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = lr2Var.e;
                        objArr2.getClass();
                        int a = def.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            lr2Var.r(a, w);
                            lr2Var.h--;
                            lr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = lr2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (lr2Var.z(obj) != lr2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                return lr2Var.size();
            default:
                return lr2Var.size();
        }
    }
}
