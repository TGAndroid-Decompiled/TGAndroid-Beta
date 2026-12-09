package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class de4 {
    public static final int c = 0;
    public final yva a = yva.g();
    public boolean b;

    static {
        new de4(0);
    }

    public de4(int i) {
        a();
        a();
    }

    public static void b(xm2 xm2Var, gcd gcdVar, int i, Object obj) {
        if (gcdVar == gcd.d) {
            xm2Var.A(i, 3);
            ((p3) obj).b(xm2Var);
            xm2Var.A(i, 4);
            return;
        }
        xm2Var.A(i, gcdVar.b);
        switch (gcdVar.ordinal()) {
            case 0:
                xm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                xm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                xm2Var.E(((Long) obj).longValue());
                return;
            case 3:
                xm2Var.E(((Long) obj).longValue());
                return;
            case 4:
                xm2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                xm2Var.t(((Long) obj).longValue());
                return;
            case 6:
                xm2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                xm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof w61) {
                    xm2Var.p((w61) obj);
                    return;
                } else {
                    xm2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(xm2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                xm2Var.C(((ly4) p3Var).a(null));
                p3Var.b(xm2Var);
                return;
            case 11:
                if (obj instanceof w61) {
                    xm2Var.p((w61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                xm2Var.C(length);
                xm2Var.m(bArr, 0, length);
                return;
            case 12:
                xm2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                xm2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                xm2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                xm2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                xm2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                xm2Var.E((longValue << 1) ^ (longValue >> 63));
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
        yva yvaVar = this.a;
        int size = yvaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = yvaVar.d(i);
            if (d.getValue() instanceof ly4) {
                ly4 ly4Var = (ly4) d.getValue();
                ly4Var.getClass();
                z49 z49Var = z49.c;
                z49Var.getClass();
                z49Var.a(ly4Var.getClass()).c(ly4Var);
                ly4Var.h();
            }
        }
        if (!yvaVar.c) {
            if (yvaVar.a.size() <= 0) {
                Iterator it = yvaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    ffc.d();
                    return;
                }
            } else {
                yvaVar.d(0).getKey().getClass();
                ffc.d();
                return;
            }
        }
        if (!yvaVar.c) {
            if (yvaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(yvaVar.b);
            }
            yvaVar.b = unmodifiableMap;
            if (yvaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(yvaVar.e);
            }
            yvaVar.e = unmodifiableMap2;
            yvaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        de4 de4Var = new de4();
        yva yvaVar = this.a;
        if (yvaVar.a.size() <= 0) {
            Iterator it = yvaVar.e().iterator();
            if (!it.hasNext()) {
                return de4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                ffc.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = yvaVar.d(0);
        if (d.getKey() != null) {
            ffc.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof de4)) {
            return false;
        }
        return this.a.equals(((de4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public de4() {
    }
}
