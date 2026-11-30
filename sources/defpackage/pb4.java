package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class pb4 {
    public static final int c = 0;
    public final bqa a = bqa.g();
    public boolean b;

    static {
        new pb4(0);
    }

    public pb4(int i) {
        a();
        a();
    }

    public static void b(gl2 gl2Var, x5d x5dVar, int i, Object obj) {
        if (x5dVar == x5d.d) {
            gl2Var.A(i, 3);
            ((p3) obj).b(gl2Var);
            gl2Var.A(i, 4);
            return;
        }
        gl2Var.A(i, x5dVar.b);
        switch (x5dVar.ordinal()) {
            case 0:
                gl2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                gl2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                gl2Var.E(((Long) obj).longValue());
                return;
            case 3:
                gl2Var.E(((Long) obj).longValue());
                return;
            case 4:
                gl2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                gl2Var.t(((Long) obj).longValue());
                return;
            case 6:
                gl2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                gl2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof o51) {
                    gl2Var.p((o51) obj);
                    return;
                } else {
                    gl2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(gl2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                gl2Var.C(((gv4) p3Var).a(null));
                p3Var.b(gl2Var);
                return;
            case 11:
                if (obj instanceof o51) {
                    gl2Var.p((o51) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                gl2Var.C(length);
                gl2Var.m(bArr, 0, length);
                return;
            case 12:
                gl2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                gl2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                gl2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                gl2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                gl2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                gl2Var.E((longValue << 1) ^ (longValue >> 63));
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
        bqa bqaVar = this.a;
        int size = bqaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = bqaVar.d(i);
            if (d.getValue() instanceof gv4) {
                gv4 gv4Var = (gv4) d.getValue();
                gv4Var.getClass();
                uy8 uy8Var = uy8.c;
                uy8Var.getClass();
                uy8Var.a(gv4Var.getClass()).c(gv4Var);
                gv4Var.h();
            }
        }
        if (!bqaVar.c) {
            if (bqaVar.a.size() <= 0) {
                Iterator it = bqaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    wtb.o();
                    return;
                }
            } else {
                bqaVar.d(0).getKey().getClass();
                wtb.o();
                return;
            }
        }
        if (!bqaVar.c) {
            if (bqaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(bqaVar.b);
            }
            bqaVar.b = unmodifiableMap;
            if (bqaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(bqaVar.e);
            }
            bqaVar.e = unmodifiableMap2;
            bqaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        pb4 pb4Var = new pb4();
        bqa bqaVar = this.a;
        if (bqaVar.a.size() <= 0) {
            Iterator it = bqaVar.e().iterator();
            if (!it.hasNext()) {
                return pb4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                wtb.o();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = bqaVar.d(0);
        if (d.getKey() != null) {
            wtb.o();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb4)) {
            return false;
        }
        return this.a.equals(((pb4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public pb4() {
    }
}
