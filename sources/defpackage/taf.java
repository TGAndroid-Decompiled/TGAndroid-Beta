package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class taf {
    public static final Class a;
    public static final adf b;
    public static final adf c;
    public static final adf d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = d(false);
        c = d(true);
        d = new Object();
    }

    public static int A(List list) {
        return list.size() << 2;
    }

    public static void B(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ywe.p(((Integer) list.get(i3)).intValue());
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    yweVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                yweVar.c(i, 0);
                yweVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ywe.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ywe.t(((Integer) list.get(i3)).intValue());
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    yweVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                yweVar.c(i, 0);
                yweVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += ywe.t((intValue << 1) ^ (intValue >> 31));
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    yweVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                yweVar.c(i, 0);
                yweVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            int i2 = 0;
            if (z) {
                yweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                yweVar.g(i3);
                while (i2 < list.size()) {
                    yweVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                yweVar.c(i, 5);
                yweVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            int i2 = 0;
            if (z) {
                yweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                yweVar.g(i3);
                while (i2 < list.size()) {
                    yweVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                yweVar.c(i, 5);
                yweVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ywe.p(((Integer) list.get(i3)).intValue());
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    yweVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                yweVar.c(i, 0);
                yweVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    yweVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                yweVar.c(i, 0);
                yweVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, kaf kafVar) {
        dre dreVar = (dre) obj;
        int t = ywe.t(i << 3);
        int c2 = dreVar.c();
        if (c2 == -1) {
            c2 = kafVar.zzb(dreVar);
            dreVar.b(c2);
        }
        return gwb.A(c2, c2, t);
    }

    public static int b(int i, List list, kaf kafVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = ywe.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            dre dreVar = (dre) list.get(i2);
            int c2 = dreVar.c();
            if (c2 == -1) {
                c2 = kafVar.zzb(dreVar);
                dreVar.b(c2);
            }
            m = gwb.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof e5f) {
            e5f e5fVar = (e5f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ywe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static adf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (adf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, uj9 uj9Var) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            byte[] bArr = yweVar.b;
            if (list instanceof r4f) {
                r4f r4fVar = (r4f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = r4fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        yweVar.c(i, 2);
                        int i3 = yweVar.d;
                        try {
                            int t = ywe.t(str.length() * 3);
                            int t2 = ywe.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                yweVar.d = i4;
                                int b2 = fef.a.b(str, bArr, i4, yweVar.e());
                                yweVar.d = i3;
                                yweVar.g((b2 - i3) - t2);
                                yweVar.d = b2;
                            } else {
                                yweVar.g(fef.a(str));
                                yweVar.d = fef.a.b(str, bArr, yweVar.d, yweVar.e());
                            }
                        } catch (IndexOutOfBoundsException e) {
                            throw new zwe(e);
                        } catch (nef e2) {
                            yweVar.d = i3;
                            ywe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(t1f.a);
                            try {
                                yweVar.g(bytes.length);
                                yweVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e3) {
                                throw new zwe(e3);
                            } catch (zwe e4) {
                                throw e4;
                            }
                        }
                    } else {
                        fwe fweVar = (fwe) d2;
                        yweVar.c(i, 2);
                        yweVar.g(fweVar.i());
                        yweVar.k(fweVar.b, fweVar.m(), fweVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                yweVar.c(i, 2);
                int i6 = yweVar.d;
                try {
                    int t3 = ywe.t(str2.length() * 3);
                    int t4 = ywe.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        yweVar.d = i7;
                        int b3 = fef.a.b(str2, bArr, i7, yweVar.e());
                        yweVar.d = i6;
                        yweVar.g((b3 - i6) - t4);
                        yweVar.d = b3;
                    } else {
                        yweVar.g(fef.a(str2));
                        yweVar.d = fef.a.b(str2, bArr, yweVar.d, yweVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new zwe(e5);
                } catch (nef e6) {
                    yweVar.d = i6;
                    ywe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(t1f.a);
                    try {
                        yweVar.g(bytes2.length);
                        yweVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new zwe(e7);
                    } catch (zwe e8) {
                        throw e8;
                    }
                }
            }
        }
    }

    public static void f(int i, List list, uj9 uj9Var, kaf kafVar) {
        if (list != null && !list.isEmpty()) {
            uj9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                uj9Var.r(i, list.get(i2), kafVar);
            }
        }
    }

    public static void g(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            int i2 = 0;
            if (z) {
                yweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                yweVar.g(i3);
                while (i2 < list.size()) {
                    yweVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                yweVar.c(i, 1);
                yweVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(adf adfVar, a1f a1fVar, a1f a1fVar2) {
        adfVar.getClass();
        edf edfVar = a1fVar.zzb;
        edf edfVar2 = a1fVar2.zzb;
        if (!edfVar2.equals(edf.f)) {
            int i = edfVar.a + edfVar2.a;
            int[] copyOf = Arrays.copyOf(edfVar.b, i);
            System.arraycopy(edfVar2.b, 0, copyOf, edfVar.a, edfVar2.a);
            Object[] copyOf2 = Arrays.copyOf(edfVar.c, i);
            System.arraycopy(edfVar2.c, 0, copyOf2, edfVar.a, edfVar2.a);
            edfVar = new edf(i, copyOf, copyOf2, true);
        }
        a1fVar.zzb = edfVar;
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static int j(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int m = ywe.m(i) * size;
        if (list instanceof r4f) {
            r4f r4fVar = (r4f) list;
            while (i2 < size) {
                Object d2 = r4fVar.d(i2);
                if (d2 instanceof fwe) {
                    int i3 = ((fwe) d2).i();
                    m = gwb.A(i3, i3, m);
                } else {
                    m = ywe.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof fwe) {
                int i4 = ((fwe) obj).i();
                m = gwb.A(i4, i4, m);
            } else {
                m = ywe.f((String) obj) + m;
            }
            i2++;
        }
        return m;
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof e5f) {
            e5f e5fVar = (e5f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ywe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, uj9 uj9Var) {
        if (list != null && !list.isEmpty()) {
            uj9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                ywe yweVar = (ywe) uj9Var.b;
                fwe fweVar = (fwe) list.get(i2);
                yweVar.c(i, 2);
                yweVar.g(fweVar.i());
                yweVar.k(fweVar.b, fweVar.m(), fweVar.i());
            }
        }
    }

    public static void m(int i, List list, uj9 uj9Var, kaf kafVar) {
        if (list != null && !list.isEmpty()) {
            uj9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                uj9Var.u(i, list.get(i2), kafVar);
            }
        }
    }

    public static void n(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            int i2 = 0;
            if (z) {
                yweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                yweVar.g(i3);
                while (i2 < list.size()) {
                    yweVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                yweVar.c(i, 5);
                yweVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = ywe.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((fwe) list.get(i2)).i();
            m = gwb.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof e5f) {
                ku2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += ywe.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ywe.o(((Long) list.get(i3)).longValue());
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    yweVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                yweVar.c(i, 0);
                yweVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j1f) {
            j1f j1fVar = (j1f) list;
            int i2 = 0;
            while (i < size) {
                j1fVar.j(i);
                i2 += ywe.p(j1fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ywe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ywe.o(((Long) list.get(i3)).longValue());
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    yweVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                yweVar.c(i, 0);
                yweVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j1f) {
            j1f j1fVar = (j1f) list;
            int i2 = 0;
            while (i < size) {
                j1fVar.j(i);
                i2 += ywe.p(j1fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ywe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            if (z) {
                yweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += ywe.o((longValue << 1) ^ (longValue >> 63));
                }
                yweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    yweVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                yweVar.c(i, 0);
                yweVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j1f) {
            j1f j1fVar = (j1f) list;
            int i2 = 0;
            while (i < size) {
                j1fVar.j(i);
                i2 += ywe.t(j1fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ywe.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            int i2 = 0;
            if (z) {
                yweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                yweVar.g(i3);
                while (i2 < list.size()) {
                    yweVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                yweVar.c(i, 1);
                yweVar.j(longValue);
                i2++;
            }
        }
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j1f) {
            j1f j1fVar = (j1f) list;
            int i2 = 0;
            while (i < size) {
                j1fVar.j(i);
                int i3 = j1fVar.b[i];
                i2 += ywe.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += ywe.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, uj9 uj9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            ywe yweVar = (ywe) uj9Var.b;
            int i2 = 0;
            if (z) {
                yweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                yweVar.g(i3);
                while (i2 < list.size()) {
                    yweVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                yweVar.c(i, 1);
                yweVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ywe.v(i) * size;
    }
}
