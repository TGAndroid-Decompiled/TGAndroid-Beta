package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class spf {
    public static final Class a;
    public static final zrf b;
    public static final zrf c;
    public static final zrf d;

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

    public static void B(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zbf.p(((Integer) list.get(i3)).intValue());
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zbfVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                zbfVar.c(i, 0);
                zbfVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbf.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zbf.t(((Integer) list.get(i3)).intValue());
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zbfVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                zbfVar.c(i, 0);
                zbfVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += zbf.t((intValue << 1) ^ (intValue >> 31));
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    zbfVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                zbfVar.c(i, 0);
                zbfVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            int i2 = 0;
            if (z) {
                zbfVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                zbfVar.g(i3);
                while (i2 < list.size()) {
                    zbfVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                zbfVar.c(i, 5);
                zbfVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            int i2 = 0;
            if (z) {
                zbfVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                zbfVar.g(i3);
                while (i2 < list.size()) {
                    zbfVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                zbfVar.c(i, 5);
                zbfVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zbf.p(((Integer) list.get(i3)).intValue());
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zbfVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                zbfVar.c(i, 0);
                zbfVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zbfVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                zbfVar.c(i, 0);
                zbfVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, kpf kpfVar) {
        e6f e6fVar = (e6f) obj;
        int t = zbf.t(i << 3);
        int c2 = e6fVar.c();
        if (c2 == -1) {
            c2 = kpfVar.zzb(e6fVar);
            e6fVar.b(c2);
        }
        return ide.k(c2, c2, t);
    }

    public static int b(int i, List list, kpf kpfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = zbf.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            e6f e6fVar = (e6f) list.get(i2);
            int c2 = e6fVar.c();
            if (c2 == -1) {
                c2 = kpfVar.zzb(e6fVar);
                e6fVar.b(c2);
            }
            m = ide.k(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fkf) {
            fkf fkfVar = (fkf) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += zbf.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static zrf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (zrf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, hee heeVar) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            byte[] bArr = zbfVar.b;
            if (list instanceof sjf) {
                sjf sjfVar = (sjf) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object e = sjfVar.e(i2);
                    if (e instanceof String) {
                        String str = (String) e;
                        zbfVar.c(i, 2);
                        int i3 = zbfVar.d;
                        try {
                            int t = zbf.t(str.length() * 3);
                            int t2 = zbf.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                zbfVar.d = i4;
                                int b2 = etf.a.b(str, bArr, i4, zbfVar.e());
                                zbfVar.d = i3;
                                zbfVar.g((b2 - i3) - t2);
                                zbfVar.d = b2;
                            } else {
                                zbfVar.g(etf.a(str));
                                zbfVar.d = etf.a.b(str, bArr, zbfVar.d, zbfVar.e());
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            throw new acf(e2);
                        } catch (ntf e3) {
                            zbfVar.d = i3;
                            zbf.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
                            byte[] bytes = str.getBytes(ugf.a);
                            try {
                                zbfVar.g(bytes.length);
                                zbfVar.k(bytes, 0, bytes.length);
                            } catch (acf e4) {
                                throw e4;
                            } catch (IndexOutOfBoundsException e5) {
                                throw new acf(e5);
                            }
                        }
                    } else {
                        gbf gbfVar = (gbf) e;
                        zbfVar.c(i, 2);
                        zbfVar.g(gbfVar.g());
                        zbfVar.k(gbfVar.b, gbfVar.m(), gbfVar.g());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                zbfVar.c(i, 2);
                int i6 = zbfVar.d;
                try {
                    int t3 = zbf.t(str2.length() * 3);
                    int t4 = zbf.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        zbfVar.d = i7;
                        int b3 = etf.a.b(str2, bArr, i7, zbfVar.e());
                        zbfVar.d = i6;
                        zbfVar.g((b3 - i6) - t4);
                        zbfVar.d = b3;
                    } else {
                        zbfVar.g(etf.a(str2));
                        zbfVar.d = etf.a.b(str2, bArr, zbfVar.d, zbfVar.e());
                    }
                } catch (IndexOutOfBoundsException e6) {
                    throw new acf(e6);
                } catch (ntf e7) {
                    zbfVar.d = i6;
                    zbf.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e7);
                    byte[] bytes2 = str2.getBytes(ugf.a);
                    try {
                        zbfVar.g(bytes2.length);
                        zbfVar.k(bytes2, 0, bytes2.length);
                    } catch (acf e8) {
                        throw e8;
                    } catch (IndexOutOfBoundsException e9) {
                        throw new acf(e9);
                    }
                }
            }
        }
    }

    public static void f(int i, List list, hee heeVar, kpf kpfVar) {
        if (list != null && !list.isEmpty()) {
            heeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                heeVar.g(i, list.get(i2), kpfVar);
            }
        }
    }

    public static void g(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            int i2 = 0;
            if (z) {
                zbfVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                zbfVar.g(i3);
                while (i2 < list.size()) {
                    zbfVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                zbfVar.c(i, 1);
                zbfVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(zrf zrfVar, bgf bgfVar, bgf bgfVar2) {
        zrfVar.getClass();
        dsf dsfVar = bgfVar.zzb;
        dsf dsfVar2 = bgfVar2.zzb;
        if (!dsfVar2.equals(dsf.f)) {
            int i = dsfVar.a + dsfVar2.a;
            int[] copyOf = Arrays.copyOf(dsfVar.b, i);
            System.arraycopy(dsfVar2.b, 0, copyOf, dsfVar.a, dsfVar2.a);
            Object[] copyOf2 = Arrays.copyOf(dsfVar.c, i);
            System.arraycopy(dsfVar2.c, 0, copyOf2, dsfVar.a, dsfVar2.a);
            dsfVar = new dsf(i, copyOf, copyOf2, true);
        }
        bgfVar.zzb = dsfVar;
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
        int m = zbf.m(i) * size;
        if (list instanceof sjf) {
            sjf sjfVar = (sjf) list;
            while (i2 < size) {
                Object e = sjfVar.e(i2);
                if (e instanceof gbf) {
                    int g = ((gbf) e).g();
                    m = ide.k(g, g, m);
                } else {
                    m = zbf.f((String) e) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof gbf) {
                int g2 = ((gbf) obj).g();
                m = ide.k(g2, g2, m);
            } else {
                m = zbf.f((String) obj) + m;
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
        if (list instanceof fkf) {
            fkf fkfVar = (fkf) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += zbf.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, hee heeVar) {
        if (list != null && !list.isEmpty()) {
            heeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                zbf zbfVar = (zbf) heeVar.b;
                gbf gbfVar = (gbf) list.get(i2);
                zbfVar.c(i, 2);
                zbfVar.g(gbfVar.g());
                zbfVar.k(gbfVar.b, gbfVar.m(), gbfVar.g());
            }
        }
    }

    public static void m(int i, List list, hee heeVar, kpf kpfVar) {
        if (list != null && !list.isEmpty()) {
            heeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                heeVar.i(i, list.get(i2), kpfVar);
            }
        }
    }

    public static void n(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            int i2 = 0;
            if (z) {
                zbfVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                zbfVar.g(i3);
                while (i2 < list.size()) {
                    zbfVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                zbfVar.c(i, 5);
                zbfVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = zbf.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((gbf) list.get(i2)).g();
            m = ide.k(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof fkf) {
                ax2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += zbf.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zbf.o(((Long) list.get(i3)).longValue());
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zbfVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                zbfVar.c(i, 0);
                zbfVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof kgf) {
            kgf kgfVar = (kgf) list;
            int i2 = 0;
            while (i < size) {
                kgfVar.h(i);
                i2 += zbf.p(kgfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zbf.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zbf.o(((Long) list.get(i3)).longValue());
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zbfVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                zbfVar.c(i, 0);
                zbfVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof kgf) {
            kgf kgfVar = (kgf) list;
            int i2 = 0;
            while (i < size) {
                kgfVar.h(i);
                i2 += zbf.p(kgfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zbf.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            if (z) {
                zbfVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += zbf.o((longValue << 1) ^ (longValue >> 63));
                }
                zbfVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    zbfVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                zbfVar.c(i, 0);
                zbfVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof kgf) {
            kgf kgfVar = (kgf) list;
            int i2 = 0;
            while (i < size) {
                kgfVar.h(i);
                i2 += zbf.t(kgfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zbf.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            int i2 = 0;
            if (z) {
                zbfVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                zbfVar.g(i3);
                while (i2 < list.size()) {
                    zbfVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                zbfVar.c(i, 1);
                zbfVar.j(longValue);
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
        if (list instanceof kgf) {
            kgf kgfVar = (kgf) list;
            int i2 = 0;
            while (i < size) {
                kgfVar.h(i);
                int i3 = kgfVar.b[i];
                i2 += zbf.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += zbf.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, hee heeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zbf zbfVar = (zbf) heeVar.b;
            int i2 = 0;
            if (z) {
                zbfVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                zbfVar.g(i3);
                while (i2 < list.size()) {
                    zbfVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                zbfVar.c(i, 1);
                zbfVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zbf.v(i) * size;
    }
}
