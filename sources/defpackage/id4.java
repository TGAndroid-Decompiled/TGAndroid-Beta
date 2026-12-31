package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class id4 {
    public static final int c = 0;
    public final tqa a = tqa.g();
    public boolean b;

    static {
        new id4(0);
    }

    public id4(int i) {
        a();
        a();
    }

    public static void b(fl2 fl2Var, dcg dcgVar, int i, Object obj) {
        if (dcgVar == dcg.d) {
            fl2Var.A(i, 3);
            ((q3) obj).b(fl2Var);
            fl2Var.A(i, 4);
            return;
        }
        fl2Var.A(i, dcgVar.b);
        switch (dcgVar.ordinal()) {
            case 0:
                fl2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                fl2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                fl2Var.E(((Long) obj).longValue());
                return;
            case 3:
                fl2Var.E(((Long) obj).longValue());
                return;
            case 4:
                fl2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                fl2Var.t(((Long) obj).longValue());
                return;
            case 6:
                fl2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                fl2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof v61) {
                    fl2Var.p((v61) obj);
                    return;
                } else {
                    fl2Var.z((String) obj);
                    return;
                }
            case 9:
                ((q3) obj).b(fl2Var);
                return;
            case 10:
                q3 q3Var = (q3) obj;
                fl2Var.C(((mx4) q3Var).a(null));
                q3Var.b(fl2Var);
                return;
            case 11:
                if (obj instanceof v61) {
                    fl2Var.p((v61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                fl2Var.C(length);
                fl2Var.m(bArr, 0, length);
                return;
            case 12:
                fl2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                fl2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                fl2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                fl2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                fl2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                fl2Var.E((longValue << 1) ^ (longValue >> 63));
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
        tqa tqaVar = this.a;
        int size = tqaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = tqaVar.d(i);
            if (d.getValue() instanceof mx4) {
                mx4 mx4Var = (mx4) d.getValue();
                mx4Var.getClass();
                q19 q19Var = q19.c;
                q19Var.getClass();
                q19Var.a(mx4Var.getClass()).c(mx4Var);
                mx4Var.h();
            }
        }
        if (!tqaVar.c) {
            if (tqaVar.a.size() <= 0) {
                Iterator it = tqaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    v8f.e();
                    return;
                }
            } else {
                tqaVar.d(0).getKey().getClass();
                v8f.e();
                return;
            }
        }
        if (!tqaVar.c) {
            if (tqaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(tqaVar.b);
            }
            tqaVar.b = unmodifiableMap;
            if (tqaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(tqaVar.e);
            }
            tqaVar.e = unmodifiableMap2;
            tqaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        id4 id4Var = new id4();
        tqa tqaVar = this.a;
        if (tqaVar.a.size() <= 0) {
            Iterator it = tqaVar.e().iterator();
            if (!it.hasNext()) {
                return id4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                v8f.e();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = tqaVar.d(0);
        if (d.getKey() != null) {
            v8f.e();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id4)) {
            return false;
        }
        return this.a.equals(((id4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public id4() {
    }
}
