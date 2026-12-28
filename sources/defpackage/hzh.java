package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class hzh {
    public static final Class a;
    public static final o1i b;
    public static final o1i c;
    public static final o1i d;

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

    public static void B(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += mlh.p(((Integer) list.get(i3)).intValue());
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    mlhVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                mlhVar.c(i, 0);
                mlhVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return mlh.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += mlh.t(((Integer) list.get(i3)).intValue());
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    mlhVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                mlhVar.c(i, 0);
                mlhVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += mlh.t((intValue << 1) ^ (intValue >> 31));
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    mlhVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                mlhVar.c(i, 0);
                mlhVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            int i2 = 0;
            if (z) {
                mlhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                mlhVar.g(i3);
                while (i2 < list.size()) {
                    mlhVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                mlhVar.c(i, 5);
                mlhVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            int i2 = 0;
            if (z) {
                mlhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                mlhVar.g(i3);
                while (i2 < list.size()) {
                    mlhVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                mlhVar.c(i, 5);
                mlhVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += mlh.p(((Integer) list.get(i3)).intValue());
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    mlhVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                mlhVar.c(i, 0);
                mlhVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    mlhVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                mlhVar.c(i, 0);
                mlhVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, zyh zyhVar) {
        rfh rfhVar = (rfh) obj;
        int t = mlh.t(i << 3);
        int c2 = rfhVar.c();
        if (c2 == -1) {
            c2 = zyhVar.zzb(rfhVar);
            rfhVar.b(c2);
        }
        return fhg.m(c2, c2, t);
    }

    public static int b(int i, List list, zyh zyhVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = mlh.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            rfh rfhVar = (rfh) list.get(i2);
            int c2 = rfhVar.c();
            if (c2 == -1) {
                c2 = zyhVar.zzb(rfhVar);
                rfhVar.b(c2);
            }
            m = fhg.m(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sth) {
            sth sthVar = (sth) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mlh.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static o1i d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (o1i) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, afe afeVar) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            byte[] bArr = mlhVar.b;
            if (list instanceof fth) {
                fth fthVar = (fth) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object e = fthVar.e(i2);
                    if (e instanceof String) {
                        String str = (String) e;
                        mlhVar.c(i, 2);
                        int i3 = mlhVar.d;
                        try {
                            int t = mlh.t(str.length() * 3);
                            int t2 = mlh.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                mlhVar.d = i4;
                                int b2 = s2i.a.b(str, bArr, i4, mlhVar.e());
                                mlhVar.d = i3;
                                mlhVar.g((b2 - i3) - t2);
                                mlhVar.d = b2;
                            } else {
                                mlhVar.g(s2i.a(str));
                                mlhVar.d = s2i.a.b(str, bArr, mlhVar.d, mlhVar.e());
                            }
                        } catch (b3i e2) {
                            mlhVar.d = i3;
                            mlh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(hqh.a);
                            try {
                                mlhVar.g(bytes.length);
                                mlhVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e3) {
                                throw new nlh(e3);
                            } catch (nlh e4) {
                                throw e4;
                            }
                        } catch (IndexOutOfBoundsException e5) {
                            throw new nlh(e5);
                        }
                    } else {
                        tkh tkhVar = (tkh) e;
                        mlhVar.c(i, 2);
                        mlhVar.g(tkhVar.g());
                        mlhVar.k(tkhVar.b, tkhVar.m(), tkhVar.g());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                mlhVar.c(i, 2);
                int i6 = mlhVar.d;
                try {
                    int t3 = mlh.t(str2.length() * 3);
                    int t4 = mlh.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        mlhVar.d = i7;
                        int b3 = s2i.a.b(str2, bArr, i7, mlhVar.e());
                        mlhVar.d = i6;
                        mlhVar.g((b3 - i6) - t4);
                        mlhVar.d = b3;
                    } else {
                        mlhVar.g(s2i.a(str2));
                        mlhVar.d = s2i.a.b(str2, bArr, mlhVar.d, mlhVar.e());
                    }
                } catch (b3i e6) {
                    mlhVar.d = i6;
                    mlh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(hqh.a);
                    try {
                        mlhVar.g(bytes2.length);
                        mlhVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new nlh(e7);
                    } catch (nlh e8) {
                        throw e8;
                    }
                } catch (IndexOutOfBoundsException e9) {
                    throw new nlh(e9);
                }
            }
        }
    }

    public static void f(int i, List list, afe afeVar, zyh zyhVar) {
        if (list != null && !list.isEmpty()) {
            afeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                afeVar.f(i, list.get(i2), zyhVar);
            }
        }
    }

    public static void g(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            int i2 = 0;
            if (z) {
                mlhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                mlhVar.g(i3);
                while (i2 < list.size()) {
                    mlhVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                mlhVar.c(i, 1);
                mlhVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(o1i o1iVar, oph ophVar, oph ophVar2) {
        o1iVar.getClass();
        r1i r1iVar = ophVar.zzb;
        r1i r1iVar2 = ophVar2.zzb;
        if (!r1iVar2.equals(r1i.f)) {
            int i = r1iVar.a + r1iVar2.a;
            int[] copyOf = Arrays.copyOf(r1iVar.b, i);
            System.arraycopy(r1iVar2.b, 0, copyOf, r1iVar.a, r1iVar2.a);
            Object[] copyOf2 = Arrays.copyOf(r1iVar.c, i);
            System.arraycopy(r1iVar2.c, 0, copyOf2, r1iVar.a, r1iVar2.a);
            r1iVar = new r1i(i, copyOf, copyOf2, true);
        }
        ophVar.zzb = r1iVar;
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
        int m = mlh.m(i) * size;
        if (list instanceof fth) {
            fth fthVar = (fth) list;
            while (i2 < size) {
                Object e = fthVar.e(i2);
                if (e instanceof tkh) {
                    int g = ((tkh) e).g();
                    m = fhg.m(g, g, m);
                } else {
                    m = mlh.f((String) e) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof tkh) {
                int g2 = ((tkh) obj).g();
                m = fhg.m(g2, g2, m);
            } else {
                m = mlh.f((String) obj) + m;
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
        if (list instanceof sth) {
            sth sthVar = (sth) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mlh.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, afe afeVar) {
        if (list != null && !list.isEmpty()) {
            afeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                mlh mlhVar = (mlh) afeVar.b;
                tkh tkhVar = (tkh) list.get(i2);
                mlhVar.c(i, 2);
                mlhVar.g(tkhVar.g());
                mlhVar.k(tkhVar.b, tkhVar.m(), tkhVar.g());
            }
        }
    }

    public static void m(int i, List list, afe afeVar, zyh zyhVar) {
        if (list != null && !list.isEmpty()) {
            afeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                afeVar.l(i, list.get(i2), zyhVar);
            }
        }
    }

    public static void n(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            int i2 = 0;
            if (z) {
                mlhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                mlhVar.g(i3);
                while (i2 < list.size()) {
                    mlhVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                mlhVar.c(i, 5);
                mlhVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = mlh.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((tkh) list.get(i2)).g();
            m = fhg.m(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof sth) {
                du2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += mlh.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += mlh.o(((Long) list.get(i3)).longValue());
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    mlhVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                mlhVar.c(i, 0);
                mlhVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xph) {
            xph xphVar = (xph) list;
            int i2 = 0;
            while (i < size) {
                xphVar.h(i);
                i2 += mlh.p(xphVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mlh.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += mlh.o(((Long) list.get(i3)).longValue());
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    mlhVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                mlhVar.c(i, 0);
                mlhVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xph) {
            xph xphVar = (xph) list;
            int i2 = 0;
            while (i < size) {
                xphVar.h(i);
                i2 += mlh.p(xphVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mlh.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            if (z) {
                mlhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += mlh.o((longValue << 1) ^ (longValue >> 63));
                }
                mlhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    mlhVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                mlhVar.c(i, 0);
                mlhVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xph) {
            xph xphVar = (xph) list;
            int i2 = 0;
            while (i < size) {
                xphVar.h(i);
                i2 += mlh.t(xphVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mlh.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            int i2 = 0;
            if (z) {
                mlhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                mlhVar.g(i3);
                while (i2 < list.size()) {
                    mlhVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                mlhVar.c(i, 1);
                mlhVar.j(longValue);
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
        if (list instanceof xph) {
            xph xphVar = (xph) list;
            int i2 = 0;
            while (i < size) {
                xphVar.h(i);
                int i3 = xphVar.b[i];
                i2 += mlh.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += mlh.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, afe afeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mlh mlhVar = (mlh) afeVar.b;
            int i2 = 0;
            if (z) {
                mlhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                mlhVar.g(i3);
                while (i2 < list.size()) {
                    mlhVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                mlhVar.c(i, 1);
                mlhVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return mlh.v(i) * size;
    }
}
