package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class dj4 {
    public static final int c = 0;
    public final s6b a = s6b.g();
    public boolean b;

    static {
        new dj4(0);
    }

    public dj4(int i) {
        a();
        a();
    }

    public static void b(gp2 gp2Var, jaf jafVar, int i, Object obj) {
        if (jafVar == jaf.d) {
            gp2Var.A(i, 3);
            ((p3) obj).b(gp2Var);
            gp2Var.A(i, 4);
            return;
        }
        gp2Var.A(i, jafVar.b);
        switch (jafVar.ordinal()) {
            case 0:
                gp2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                gp2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                gp2Var.E(((Long) obj).longValue());
                return;
            case 3:
                gp2Var.E(((Long) obj).longValue());
                return;
            case 4:
                gp2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                gp2Var.t(((Long) obj).longValue());
                return;
            case 6:
                gp2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                gp2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof k81) {
                    gp2Var.p((k81) obj);
                    return;
                } else {
                    gp2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(gp2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                gp2Var.C(((c45) p3Var).a(null));
                p3Var.b(gp2Var);
                return;
            case 11:
                if (obj instanceof k81) {
                    gp2Var.p((k81) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                gp2Var.C(length);
                gp2Var.m(bArr, 0, length);
                return;
            case 12:
                gp2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                gp2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                gp2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                gp2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                gp2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                gp2Var.E((longValue << 1) ^ (longValue >> 63));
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
        s6b s6bVar = this.a;
        int size = s6bVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = s6bVar.d(i);
            if (d.getValue() instanceof c45) {
                c45 c45Var = (c45) d.getValue();
                c45Var.getClass();
                ce9 ce9Var = ce9.c;
                ce9Var.getClass();
                ce9Var.a(c45Var.getClass()).c(c45Var);
                c45Var.h();
            }
        }
        if (!s6bVar.c) {
            if (s6bVar.a.size() <= 0) {
                Iterator it = s6bVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    zwd.f();
                    return;
                }
            } else {
                s6bVar.d(0).getKey().getClass();
                zwd.f();
                return;
            }
        }
        if (!s6bVar.c) {
            if (s6bVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(s6bVar.b);
            }
            s6bVar.b = unmodifiableMap;
            if (s6bVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(s6bVar.e);
            }
            s6bVar.e = unmodifiableMap2;
            s6bVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        dj4 dj4Var = new dj4();
        s6b s6bVar = this.a;
        if (s6bVar.a.size() <= 0) {
            Iterator it = s6bVar.e().iterator();
            if (!it.hasNext()) {
                return dj4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                zwd.f();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = s6bVar.d(0);
        if (d.getKey() != null) {
            zwd.f();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj4)) {
            return false;
        }
        return this.a.equals(((dj4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public dj4() {
    }
}
