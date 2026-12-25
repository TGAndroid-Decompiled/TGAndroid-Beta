package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class ij4 {
    public static final int c = 0;
    public final a6b a = a6b.g();
    public boolean b;

    static {
        new ij4(0);
    }

    public ij4(int i) {
        a();
        a();
    }

    public static void b(mp2 mp2Var, vpd vpdVar, int i, Object obj) {
        if (vpdVar == vpd.d) {
            mp2Var.A(i, 3);
            ((p3) obj).b(mp2Var);
            mp2Var.A(i, 4);
            return;
        }
        mp2Var.A(i, vpdVar.b);
        switch (vpdVar.ordinal()) {
            case 0:
                mp2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                mp2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                mp2Var.E(((Long) obj).longValue());
                return;
            case 3:
                mp2Var.E(((Long) obj).longValue());
                return;
            case 4:
                mp2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                mp2Var.t(((Long) obj).longValue());
                return;
            case 6:
                mp2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                mp2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof o81) {
                    mp2Var.p((o81) obj);
                    return;
                } else {
                    mp2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(mp2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                mp2Var.C(((f45) p3Var).a(null));
                p3Var.b(mp2Var);
                return;
            case 11:
                if (obj instanceof o81) {
                    mp2Var.p((o81) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                mp2Var.C(length);
                mp2Var.m(bArr, 0, length);
                return;
            case 12:
                mp2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                mp2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                mp2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                mp2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                mp2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                mp2Var.E((longValue << 1) ^ (longValue >> 63));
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
        a6b a6bVar = this.a;
        int size = a6bVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = a6bVar.d(i);
            if (d.getValue() instanceof f45) {
                f45 f45Var = (f45) d.getValue();
                f45Var.getClass();
                gd9 gd9Var = gd9.c;
                gd9Var.getClass();
                gd9Var.a(f45Var.getClass()).c(f45Var);
                f45Var.h();
            }
        }
        if (!a6bVar.c) {
            if (a6bVar.a.size() <= 0) {
                Iterator it = a6bVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    qac.n();
                    return;
                }
            } else {
                a6bVar.d(0).getKey().getClass();
                qac.n();
                return;
            }
        }
        if (!a6bVar.c) {
            if (a6bVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(a6bVar.b);
            }
            a6bVar.b = unmodifiableMap;
            if (a6bVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(a6bVar.e);
            }
            a6bVar.e = unmodifiableMap2;
            a6bVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        ij4 ij4Var = new ij4();
        a6b a6bVar = this.a;
        if (a6bVar.a.size() <= 0) {
            Iterator it = a6bVar.e().iterator();
            if (!it.hasNext()) {
                return ij4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                qac.n();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = a6bVar.d(0);
        if (d.getKey() != null) {
            qac.n();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij4)) {
            return false;
        }
        return this.a.equals(((ij4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ij4() {
    }
}
