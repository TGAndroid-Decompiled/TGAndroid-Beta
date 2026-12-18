package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class twd extends AbstractSet {
    public final byte a;
    public final bt2 b;

    public twd(bt2 bt2Var, byte b) {
        this.a = b;
        this.b = bt2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                bt2Var.clear();
                return;
            default:
                bt2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map m = bt2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = bt2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = bt2Var.e;
                        objArr.getClass();
                        if (esf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return bt2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map m = bt2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new dwd(bt2Var, (byte) 1);
            default:
                Map m2 = bt2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new dwd(bt2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map m = bt2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!bt2Var.p()) {
                        int q = bt2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = bt2Var.b;
                        obj2.getClass();
                        int[] iArr = bt2Var.c;
                        iArr.getClass();
                        Object[] objArr = bt2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = bt2Var.e;
                        objArr2.getClass();
                        int a = tqf.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            bt2Var.o(a, q);
                            bt2Var.h--;
                            bt2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = bt2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (bt2Var.v(obj) != bt2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                return bt2Var.size();
            default:
                return bt2Var.size();
        }
    }
}
