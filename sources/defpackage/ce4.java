package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class ce4 {
    public static final int c = 0;
    public final sva a = sva.g();
    public boolean b;

    static {
        new ce4(0);
    }

    public ce4(int i) {
        a();
        a();
    }

    public static void b(xm2 xm2Var, ybd ybdVar, int i, Object obj) {
        if (ybdVar == ybd.d) {
            xm2Var.A(i, 3);
            ((p3) obj).b(xm2Var);
            xm2Var.A(i, 4);
            return;
        }
        xm2Var.A(i, ybdVar.b);
        switch (ybdVar.ordinal()) {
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
                xm2Var.C(((jy4) p3Var).a(null));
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
        sva svaVar = this.a;
        int size = svaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = svaVar.d(i);
            if (d.getValue() instanceof jy4) {
                jy4 jy4Var = (jy4) d.getValue();
                jy4Var.getClass();
                o49 o49Var = o49.c;
                o49Var.getClass();
                o49Var.a(jy4Var.getClass()).c(jy4Var);
                jy4Var.h();
            }
        }
        if (!svaVar.c) {
            if (svaVar.a.size() <= 0) {
                Iterator it = svaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    odc.d();
                    return;
                }
            } else {
                svaVar.d(0).getKey().getClass();
                odc.d();
                return;
            }
        }
        if (!svaVar.c) {
            if (svaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(svaVar.b);
            }
            svaVar.b = unmodifiableMap;
            if (svaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(svaVar.e);
            }
            svaVar.e = unmodifiableMap2;
            svaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        ce4 ce4Var = new ce4();
        sva svaVar = this.a;
        if (svaVar.a.size() <= 0) {
            Iterator it = svaVar.e().iterator();
            if (!it.hasNext()) {
                return ce4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                odc.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = svaVar.d(0);
        if (d.getKey() != null) {
            odc.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce4)) {
            return false;
        }
        return this.a.equals(((ce4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ce4() {
    }
}
