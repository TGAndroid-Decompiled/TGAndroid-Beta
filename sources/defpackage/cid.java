package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class cid extends AbstractSet {
    public final byte a;
    public final vp2 b;

    public cid(vp2 vp2Var, byte b) {
        this.a = b;
        this.b = vp2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                vp2Var.clear();
                return;
            default:
                vp2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map n = vp2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = vp2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = vp2Var.e;
                        objArr.getClass();
                        if (kdf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return vp2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map n = vp2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new rhd(vp2Var, (byte) 1);
            default:
                Map n2 = vp2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new rhd(vp2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map n = vp2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!vp2Var.t()) {
                        int w = vp2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = vp2Var.b;
                        obj2.getClass();
                        int[] iArr = vp2Var.c;
                        iArr.getClass();
                        Object[] objArr = vp2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = vp2Var.e;
                        objArr2.getClass();
                        int a = x8f.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            vp2Var.r(a, w);
                            vp2Var.h--;
                            vp2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = vp2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (vp2Var.z(obj) != vp2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                return vp2Var.size();
            default:
                return vp2Var.size();
        }
    }
}
