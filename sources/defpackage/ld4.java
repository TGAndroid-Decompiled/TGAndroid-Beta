package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class ld4 {
    public static final int c = 0;
    public final gta a = gta.g();
    public boolean b;

    static {
        new ld4(0);
    }

    public ld4(int i) {
        a();
        a();
    }

    public static void b(om2 om2Var, s9d s9dVar, int i, Object obj) {
        if (s9dVar == s9d.d) {
            om2Var.A(i, 3);
            ((p3) obj).b(om2Var);
            om2Var.A(i, 4);
            return;
        }
        om2Var.A(i, s9dVar.b);
        switch (s9dVar.ordinal()) {
            case 0:
                om2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                om2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                om2Var.E(((Long) obj).longValue());
                return;
            case 3:
                om2Var.E(((Long) obj).longValue());
                return;
            case 4:
                om2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                om2Var.t(((Long) obj).longValue());
                return;
            case 6:
                om2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                om2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof l61) {
                    om2Var.p((l61) obj);
                    return;
                } else {
                    om2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(om2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                om2Var.C(((rx4) p3Var).a(null));
                p3Var.b(om2Var);
                return;
            case 11:
                if (obj instanceof l61) {
                    om2Var.p((l61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                om2Var.C(length);
                om2Var.m(bArr, 0, length);
                return;
            case 12:
                om2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                om2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                om2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                om2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                om2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                om2Var.E((longValue << 1) ^ (longValue >> 63));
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
        gta gtaVar = this.a;
        int size = gtaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = gtaVar.d(i);
            if (d.getValue() instanceof rx4) {
                rx4 rx4Var = (rx4) d.getValue();
                rx4Var.getClass();
                x19 x19Var = x19.c;
                x19Var.getClass();
                x19Var.a(rx4Var.getClass()).c(rx4Var);
                rx4Var.h();
            }
        }
        if (!gtaVar.c) {
            if (gtaVar.a.size() <= 0) {
                Iterator it = gtaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    qkc.c();
                    return;
                }
            } else {
                gtaVar.d(0).getKey().getClass();
                qkc.c();
                return;
            }
        }
        if (!gtaVar.c) {
            if (gtaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(gtaVar.b);
            }
            gtaVar.b = unmodifiableMap;
            if (gtaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(gtaVar.e);
            }
            gtaVar.e = unmodifiableMap2;
            gtaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        ld4 ld4Var = new ld4();
        gta gtaVar = this.a;
        if (gtaVar.a.size() <= 0) {
            Iterator it = gtaVar.e().iterator();
            if (!it.hasNext()) {
                return ld4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                qkc.c();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = gtaVar.d(0);
        if (d.getKey() != null) {
            qkc.c();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld4)) {
            return false;
        }
        return this.a.equals(((ld4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ld4() {
    }
}
