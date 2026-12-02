package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class o8f {
    public static final Class a;
    public static final vaf b;
    public static final vaf c;
    public static final vaf d;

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

    public static void B(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += tue.p(((Integer) list.get(i3)).intValue());
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    tueVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                tueVar.c(i, 0);
                tueVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return tue.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += tue.t(((Integer) list.get(i3)).intValue());
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    tueVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                tueVar.c(i, 0);
                tueVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += tue.t((intValue << 1) ^ (intValue >> 31));
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    tueVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                tueVar.c(i, 0);
                tueVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            int i2 = 0;
            if (z) {
                tueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                tueVar.g(i3);
                while (i2 < list.size()) {
                    tueVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                tueVar.c(i, 5);
                tueVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            int i2 = 0;
            if (z) {
                tueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                tueVar.g(i3);
                while (i2 < list.size()) {
                    tueVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                tueVar.c(i, 5);
                tueVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += tue.p(((Integer) list.get(i3)).intValue());
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    tueVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                tueVar.c(i, 0);
                tueVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    tueVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                tueVar.c(i, 0);
                tueVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, f8f f8fVar) {
        yoe yoeVar = (yoe) obj;
        int t = tue.t(i << 3);
        int c2 = yoeVar.c();
        if (c2 == -1) {
            c2 = f8fVar.zzb(yoeVar);
            yoeVar.b(c2);
        }
        return utb.A(c2, c2, t);
    }

    public static int b(int i, List list, f8f f8fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = tue.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            yoe yoeVar = (yoe) list.get(i2);
            int c2 = yoeVar.c();
            if (c2 == -1) {
                c2 = f8fVar.zzb(yoeVar);
                yoeVar.b(c2);
            }
            m = utb.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof z2f) {
            z2f z2fVar = (z2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += tue.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static vaf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (vaf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, yc9 yc9Var) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            byte[] bArr = tueVar.b;
            if (list instanceof m2f) {
                m2f m2fVar = (m2f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = m2fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        tueVar.c(i, 2);
                        int i3 = tueVar.d;
                        try {
                            int t = tue.t(str.length() * 3);
                            int t2 = tue.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                tueVar.d = i4;
                                int b2 = zbf.a.b(str, bArr, i4, tueVar.e());
                                tueVar.d = i3;
                                tueVar.g((b2 - i3) - t2);
                                tueVar.d = b2;
                            } else {
                                tueVar.g(zbf.a(str));
                                tueVar.d = zbf.a.b(str, bArr, tueVar.d, tueVar.e());
                            }
                        } catch (icf e) {
                            tueVar.d = i3;
                            tue.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(oze.a);
                            try {
                                tueVar.g(bytes.length);
                                tueVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new uue(e2);
                            } catch (uue e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new uue(e4);
                        }
                    } else {
                        aue aueVar = (aue) d2;
                        tueVar.c(i, 2);
                        tueVar.g(aueVar.i());
                        tueVar.k(aueVar.b, aueVar.m(), aueVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                tueVar.c(i, 2);
                int i6 = tueVar.d;
                try {
                    int t3 = tue.t(str2.length() * 3);
                    int t4 = tue.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        tueVar.d = i7;
                        int b3 = zbf.a.b(str2, bArr, i7, tueVar.e());
                        tueVar.d = i6;
                        tueVar.g((b3 - i6) - t4);
                        tueVar.d = b3;
                    } else {
                        tueVar.g(zbf.a(str2));
                        tueVar.d = zbf.a.b(str2, bArr, tueVar.d, tueVar.e());
                    }
                } catch (icf e5) {
                    tueVar.d = i6;
                    tue.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(oze.a);
                    try {
                        tueVar.g(bytes2.length);
                        tueVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new uue(e6);
                    } catch (uue e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new uue(e8);
                }
            }
        }
    }

    public static void f(int i, List list, yc9 yc9Var, f8f f8fVar) {
        if (list != null && !list.isEmpty()) {
            yc9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                yc9Var.r(i, list.get(i2), f8fVar);
            }
        }
    }

    public static void g(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            int i2 = 0;
            if (z) {
                tueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                tueVar.g(i3);
                while (i2 < list.size()) {
                    tueVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                tueVar.c(i, 1);
                tueVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(vaf vafVar, vye vyeVar, vye vyeVar2) {
        vafVar.getClass();
        zaf zafVar = vyeVar.zzb;
        zaf zafVar2 = vyeVar2.zzb;
        if (!zafVar2.equals(zaf.f)) {
            int i = zafVar.a + zafVar2.a;
            int[] copyOf = Arrays.copyOf(zafVar.b, i);
            System.arraycopy(zafVar2.b, 0, copyOf, zafVar.a, zafVar2.a);
            Object[] copyOf2 = Arrays.copyOf(zafVar.c, i);
            System.arraycopy(zafVar2.c, 0, copyOf2, zafVar.a, zafVar2.a);
            zafVar = new zaf(i, copyOf, copyOf2, true);
        }
        vyeVar.zzb = zafVar;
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
        int m = tue.m(i) * size;
        if (list instanceof m2f) {
            m2f m2fVar = (m2f) list;
            while (i2 < size) {
                Object d2 = m2fVar.d(i2);
                if (d2 instanceof aue) {
                    int i3 = ((aue) d2).i();
                    m = utb.A(i3, i3, m);
                } else {
                    m = tue.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof aue) {
                int i4 = ((aue) obj).i();
                m = utb.A(i4, i4, m);
            } else {
                m = tue.f((String) obj) + m;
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
        if (list instanceof z2f) {
            z2f z2fVar = (z2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += tue.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, yc9 yc9Var) {
        if (list != null && !list.isEmpty()) {
            yc9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                tue tueVar = (tue) yc9Var.b;
                aue aueVar = (aue) list.get(i2);
                tueVar.c(i, 2);
                tueVar.g(aueVar.i());
                tueVar.k(aueVar.b, aueVar.m(), aueVar.i());
            }
        }
    }

    public static void m(int i, List list, yc9 yc9Var, f8f f8fVar) {
        if (list != null && !list.isEmpty()) {
            yc9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                yc9Var.t(i, list.get(i2), f8fVar);
            }
        }
    }

    public static void n(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            int i2 = 0;
            if (z) {
                tueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                tueVar.g(i3);
                while (i2 < list.size()) {
                    tueVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                tueVar.c(i, 5);
                tueVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = tue.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((aue) list.get(i2)).i();
            m = utb.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof z2f) {
                wt2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += tue.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += tue.o(((Long) list.get(i3)).longValue());
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    tueVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                tueVar.c(i, 0);
                tueVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eze) {
            eze ezeVar = (eze) list;
            int i2 = 0;
            while (i < size) {
                ezeVar.j(i);
                i2 += tue.p(ezeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += tue.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += tue.o(((Long) list.get(i3)).longValue());
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    tueVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                tueVar.c(i, 0);
                tueVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eze) {
            eze ezeVar = (eze) list;
            int i2 = 0;
            while (i < size) {
                ezeVar.j(i);
                i2 += tue.p(ezeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += tue.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            if (z) {
                tueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += tue.o((longValue << 1) ^ (longValue >> 63));
                }
                tueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    tueVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                tueVar.c(i, 0);
                tueVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eze) {
            eze ezeVar = (eze) list;
            int i2 = 0;
            while (i < size) {
                ezeVar.j(i);
                i2 += tue.t(ezeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += tue.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            int i2 = 0;
            if (z) {
                tueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                tueVar.g(i3);
                while (i2 < list.size()) {
                    tueVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                tueVar.c(i, 1);
                tueVar.j(longValue);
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
        if (list instanceof eze) {
            eze ezeVar = (eze) list;
            int i2 = 0;
            while (i < size) {
                ezeVar.j(i);
                int i3 = ezeVar.b[i];
                i2 += tue.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += tue.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, yc9 yc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tue tueVar = (tue) yc9Var.b;
            int i2 = 0;
            if (z) {
                tueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                tueVar.g(i3);
                while (i2 < list.size()) {
                    tueVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                tueVar.c(i, 1);
                tueVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return tue.v(i) * size;
    }
}
