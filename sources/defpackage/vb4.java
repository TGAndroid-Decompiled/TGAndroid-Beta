package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class vb4 {
    public static final int c = 0;
    public final jra a = jra.g();
    public boolean b;

    static {
        new vb4(0);
    }

    public vb4(int i) {
        a();
        a();
    }

    public static void b(hl2 hl2Var, p7d p7dVar, int i, Object obj) {
        if (p7dVar == p7d.d) {
            hl2Var.A(i, 3);
            ((p3) obj).b(hl2Var);
            hl2Var.A(i, 4);
            return;
        }
        hl2Var.A(i, p7dVar.b);
        switch (p7dVar.ordinal()) {
            case 0:
                hl2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                hl2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                hl2Var.E(((Long) obj).longValue());
                return;
            case 3:
                hl2Var.E(((Long) obj).longValue());
                return;
            case 4:
                hl2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                hl2Var.t(((Long) obj).longValue());
                return;
            case 6:
                hl2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                hl2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof o51) {
                    hl2Var.p((o51) obj);
                    return;
                } else {
                    hl2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(hl2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                hl2Var.C(((bw4) p3Var).a(null));
                p3Var.b(hl2Var);
                return;
            case 11:
                if (obj instanceof o51) {
                    hl2Var.p((o51) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                hl2Var.C(length);
                hl2Var.m(bArr, 0, length);
                return;
            case 12:
                hl2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                hl2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                hl2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                hl2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                hl2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                hl2Var.E((longValue << 1) ^ (longValue >> 63));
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
        jra jraVar = this.a;
        int size = jraVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = jraVar.d(i);
            if (d.getValue() instanceof bw4) {
                bw4 bw4Var = (bw4) d.getValue();
                bw4Var.getClass();
                d09 d09Var = d09.c;
                d09Var.getClass();
                d09Var.a(bw4Var.getClass()).c(bw4Var);
                bw4Var.h();
            }
        }
        if (!jraVar.c) {
            if (jraVar.a.size() <= 0) {
                Iterator it = jraVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    fhc.d();
                    return;
                }
            } else {
                jraVar.d(0).getKey().getClass();
                fhc.d();
                return;
            }
        }
        if (!jraVar.c) {
            if (jraVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(jraVar.b);
            }
            jraVar.b = unmodifiableMap;
            if (jraVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(jraVar.e);
            }
            jraVar.e = unmodifiableMap2;
            jraVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        vb4 vb4Var = new vb4();
        jra jraVar = this.a;
        if (jraVar.a.size() <= 0) {
            Iterator it = jraVar.e().iterator();
            if (!it.hasNext()) {
                return vb4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                fhc.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = jraVar.d(0);
        if (d.getKey() != null) {
            fhc.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb4)) {
            return false;
        }
        return this.a.equals(((vb4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public vb4() {
    }
}
