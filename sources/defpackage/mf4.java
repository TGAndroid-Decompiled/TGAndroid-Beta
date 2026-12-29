package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class mf4 {
    public static final int c = 0;
    public final lxa a = lxa.g();
    public boolean b;

    static {
        new mf4(0);
    }

    public mf4(int i) {
        a();
        a();
    }

    public static void b(sm2 sm2Var, o4g o4gVar, int i, Object obj) {
        if (o4gVar == o4g.d) {
            sm2Var.A(i, 3);
            ((p3) obj).b(sm2Var);
            sm2Var.A(i, 4);
            return;
        }
        sm2Var.A(i, o4gVar.b);
        switch (o4gVar.ordinal()) {
            case 0:
                sm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                sm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                sm2Var.E(((Long) obj).longValue());
                return;
            case 3:
                sm2Var.E(((Long) obj).longValue());
                return;
            case 4:
                sm2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                sm2Var.t(((Long) obj).longValue());
                return;
            case 6:
                sm2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                sm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof h71) {
                    sm2Var.p((h71) obj);
                    return;
                } else {
                    sm2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(sm2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                sm2Var.C(((c05) p3Var).a(null));
                p3Var.b(sm2Var);
                return;
            case 11:
                if (obj instanceof h71) {
                    sm2Var.p((h71) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                sm2Var.C(length);
                sm2Var.m(bArr, 0, length);
                return;
            case 12:
                sm2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                sm2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                sm2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                sm2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                sm2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                sm2Var.E((longValue << 1) ^ (longValue >> 63));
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
        lxa lxaVar = this.a;
        int size = lxaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = lxaVar.d(i);
            if (d.getValue() instanceof c05) {
                c05 c05Var = (c05) d.getValue();
                c05Var.getClass();
                x69 x69Var = x69.c;
                x69Var.getClass();
                x69Var.a(c05Var.getClass()).c(c05Var);
                c05Var.h();
            }
        }
        if (!lxaVar.c) {
            if (lxaVar.a.size() <= 0) {
                Iterator it = lxaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    cze.e();
                    return;
                }
            } else {
                lxaVar.d(0).getKey().getClass();
                cze.e();
                return;
            }
        }
        if (!lxaVar.c) {
            if (lxaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(lxaVar.b);
            }
            lxaVar.b = unmodifiableMap;
            if (lxaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(lxaVar.e);
            }
            lxaVar.e = unmodifiableMap2;
            lxaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        mf4 mf4Var = new mf4();
        lxa lxaVar = this.a;
        if (lxaVar.a.size() <= 0) {
            Iterator it = lxaVar.e().iterator();
            if (!it.hasNext()) {
                return mf4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                cze.e();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = lxaVar.d(0);
        if (d.getKey() != null) {
            cze.e();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf4)) {
            return false;
        }
        return this.a.equals(((mf4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public mf4() {
    }
}
