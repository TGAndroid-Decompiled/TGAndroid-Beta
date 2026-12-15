package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class eod extends AbstractSet {
    public final byte a;
    public final wr2 b;

    public eod(wr2 wr2Var, byte b) {
        this.a = b;
        this.b = wr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                wr2Var.clear();
                return;
            default:
                wr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map n = wr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = wr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = wr2Var.e;
                        objArr.getClass();
                        if (ujf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map n = wr2Var.n();
                if (n != null) {
                    return n.entrySet().iterator();
                }
                return new tnd(wr2Var, (byte) 1);
            default:
                Map n2 = wr2Var.n();
                if (n2 != null) {
                    return n2.keySet().iterator();
                }
                return new tnd(wr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map n = wr2Var.n();
                if (n != null) {
                    return n.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!wr2Var.t()) {
                        int w = wr2Var.w();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = wr2Var.b;
                        obj2.getClass();
                        int[] iArr = wr2Var.c;
                        iArr.getClass();
                        Object[] objArr = wr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = wr2Var.e;
                        objArr2.getClass();
                        int a = off.a(key, value, w, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            wr2Var.r(a, w);
                            wr2Var.h--;
                            wr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map n2 = wr2Var.n();
                if (n2 != null) {
                    return n2.keySet().remove(obj);
                }
                if (wr2Var.z(obj) != wr2.y) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                return wr2Var.size();
            default:
                return wr2Var.size();
        }
    }
}
