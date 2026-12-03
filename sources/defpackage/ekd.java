package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class ekd extends AbstractSet {
    public final byte a;
    public final br2 b;

    public ekd(br2 br2Var, byte b) {
        this.a = b;
        this.b = br2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                br2Var.clear();
                return;
            default:
                br2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map n = br2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = br2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = br2Var.e;
                        objArr.getClass();
                        if (off.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return br2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map n = br2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new tjd(br2Var, (byte) 1);
            default:
                Map n2 = br2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new tjd(br2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map n = br2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!br2Var.t()) {
                        int w = br2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = br2Var.b;
                        obj2.getClass();
                        int[] iArr = br2Var.c;
                        iArr.getClass();
                        Object[] objArr = br2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = br2Var.e;
                        objArr2.getClass();
                        int a = abf.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            br2Var.r(a, w);
                            br2Var.h--;
                            br2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = br2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (br2Var.z(obj) != br2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                return br2Var.size();
            default:
                return br2Var.size();
        }
    }
}
