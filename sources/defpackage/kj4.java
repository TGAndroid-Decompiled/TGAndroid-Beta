package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class kj4 {
    public static final int c = 0;
    public final z6b a = z6b.g();
    public boolean b;

    static {
        new kj4(0);
    }

    public kj4(int i) {
        a();
        a();
    }

    public static void b(op2 op2Var, erd erdVar, int i, Object obj) {
        if (erdVar == erd.d) {
            op2Var.A(i, 3);
            ((p3) obj).b(op2Var);
            op2Var.A(i, 4);
            return;
        }
        op2Var.A(i, erdVar.b);
        switch (erdVar.ordinal()) {
            case 0:
                op2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                op2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                op2Var.E(((Long) obj).longValue());
                return;
            case 3:
                op2Var.E(((Long) obj).longValue());
                return;
            case 4:
                op2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                op2Var.t(((Long) obj).longValue());
                return;
            case 6:
                op2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                op2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof q81) {
                    op2Var.p((q81) obj);
                    return;
                } else {
                    op2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(op2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                op2Var.C(((h45) p3Var).a(null));
                p3Var.b(op2Var);
                return;
            case 11:
                if (obj instanceof q81) {
                    op2Var.p((q81) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                op2Var.C(length);
                op2Var.m(bArr, 0, length);
                return;
            case 12:
                op2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                op2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                op2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                op2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                op2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                op2Var.E((longValue << 1) ^ (longValue >> 63));
                return;
            default:
                return;
        }
    }

    public final void a() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.b) {
            return;
        }
        z6b z6bVar = this.a;
        int size = z6bVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = z6bVar.d(i);
            if (d.getValue() instanceof h45) {
                h45 h45Var = (h45) d.getValue();
                h45Var.getClass();
                ge9 ge9Var = ge9.c;
                ge9Var.getClass();
                ge9Var.a(h45Var.getClass()).c(h45Var);
                h45Var.h();
            }
        }
        if (!z6bVar.c) {
            if (z6bVar.a.size() <= 0) {
                Iterator it = z6bVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    w5c.o();
                    return;
                }
            } else {
                z6bVar.d(0).getKey().getClass();
                w5c.o();
                return;
            }
        }
        if (!z6bVar.c) {
            if (z6bVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(z6bVar.b);
            }
            z6bVar.b = unmodifiableMap;
            if (z6bVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(z6bVar.e);
            }
            z6bVar.e = unmodifiableMap2;
            z6bVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        kj4 kj4Var = new kj4();
        z6b z6bVar = this.a;
        if (z6bVar.a.size() <= 0) {
            Iterator it = z6bVar.e().iterator();
            if (!it.hasNext()) {
                return kj4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                w5c.o();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = z6bVar.d(0);
        if (d.getKey() != null) {
            w5c.o();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj4)) {
            return false;
        }
        return this.a.equals(((kj4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public kj4() {
    }
}
