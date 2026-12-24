package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class hgf {
    public static final Class a;
    public static final oif b;
    public static final oif c;
    public static final oif d;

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

    public static void B(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += n2f.p(((Integer) list.get(i3)).intValue());
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    n2fVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                n2fVar.c(i, 0);
                n2fVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return n2f.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += n2f.t(((Integer) list.get(i3)).intValue());
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    n2fVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                n2fVar.c(i, 0);
                n2fVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += n2f.t((intValue << 1) ^ (intValue >> 31));
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    n2fVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                n2fVar.c(i, 0);
                n2fVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            int i2 = 0;
            if (z) {
                n2fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                n2fVar.g(i3);
                while (i2 < list.size()) {
                    n2fVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 5);
                n2fVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            int i2 = 0;
            if (z) {
                n2fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                n2fVar.g(i3);
                while (i2 < list.size()) {
                    n2fVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 5);
                n2fVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += n2f.p(((Integer) list.get(i3)).intValue());
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    n2fVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                n2fVar.c(i, 0);
                n2fVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    n2fVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                n2fVar.c(i, 0);
                n2fVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, zff zffVar) {
        swe sweVar = (swe) obj;
        int t = n2f.t(i << 3);
        int c2 = sweVar.c();
        if (c2 == -1) {
            c2 = zffVar.zzb(sweVar);
            sweVar.b(c2);
        }
        return m0c.A(c2, c2, t);
    }

    public static int b(int i, List list, zff zffVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = n2f.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            swe sweVar = (swe) list.get(i2);
            int c2 = sweVar.c();
            if (c2 == -1) {
                c2 = zffVar.zzb(sweVar);
                sweVar.b(c2);
            }
            m = m0c.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof taf) {
            taf tafVar = (taf) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += n2f.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static oif d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (oif) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, dgd dgdVar) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            byte[] bArr = n2fVar.b;
            if (list instanceof gaf) {
                gaf gafVar = (gaf) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object e = gafVar.e(i2);
                    if (e instanceof String) {
                        String str = (String) e;
                        n2fVar.c(i, 2);
                        int i3 = n2fVar.d;
                        try {
                            int t = n2f.t(str.length() * 3);
                            int t2 = n2f.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                n2fVar.d = i4;
                                int b2 = tjf.a.b(str, bArr, i4, n2fVar.e());
                                n2fVar.d = i3;
                                n2fVar.g((b2 - i3) - t2);
                                n2fVar.d = b2;
                            } else {
                                n2fVar.g(tjf.a(str));
                                n2fVar.d = tjf.a.b(str, bArr, n2fVar.d, n2fVar.e());
                            }
                        } catch (bkf e2) {
                            n2fVar.d = i3;
                            n2f.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(i7f.a);
                            try {
                                n2fVar.g(bytes.length);
                                n2fVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e3) {
                                throw new o2f(e3);
                            } catch (o2f e4) {
                                throw e4;
                            }
                        } catch (IndexOutOfBoundsException e5) {
                            throw new o2f(e5);
                        }
                    } else {
                        u1f u1fVar = (u1f) e;
                        n2fVar.c(i, 2);
                        n2fVar.g(u1fVar.i());
                        n2fVar.k(u1fVar.b, u1fVar.m(), u1fVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                n2fVar.c(i, 2);
                int i6 = n2fVar.d;
                try {
                    int t3 = n2f.t(str2.length() * 3);
                    int t4 = n2f.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        n2fVar.d = i7;
                        int b3 = tjf.a.b(str2, bArr, i7, n2fVar.e());
                        n2fVar.d = i6;
                        n2fVar.g((b3 - i6) - t4);
                        n2fVar.d = b3;
                    } else {
                        n2fVar.g(tjf.a(str2));
                        n2fVar.d = tjf.a.b(str2, bArr, n2fVar.d, n2fVar.e());
                    }
                } catch (bkf e6) {
                    n2fVar.d = i6;
                    n2f.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(i7f.a);
                    try {
                        n2fVar.g(bytes2.length);
                        n2fVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new o2f(e7);
                    } catch (o2f e8) {
                        throw e8;
                    }
                } catch (IndexOutOfBoundsException e9) {
                    throw new o2f(e9);
                }
            }
        }
    }

    public static void f(int i, List list, dgd dgdVar, zff zffVar) {
        if (list != null && !list.isEmpty()) {
            dgdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                dgdVar.b(i, list.get(i2), zffVar);
            }
        }
    }

    public static void g(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            int i2 = 0;
            if (z) {
                n2fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                n2fVar.g(i3);
                while (i2 < list.size()) {
                    n2fVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                n2fVar.c(i, 1);
                n2fVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(oif oifVar, p6f p6fVar, p6f p6fVar2) {
        oifVar.getClass();
        sif sifVar = p6fVar.zzb;
        sif sifVar2 = p6fVar2.zzb;
        if (!sifVar2.equals(sif.f)) {
            int i = sifVar.a + sifVar2.a;
            int[] copyOf = Arrays.copyOf(sifVar.b, i);
            System.arraycopy(sifVar2.b, 0, copyOf, sifVar.a, sifVar2.a);
            Object[] copyOf2 = Arrays.copyOf(sifVar.c, i);
            System.arraycopy(sifVar2.c, 0, copyOf2, sifVar.a, sifVar2.a);
            sifVar = new sif(i, copyOf, copyOf2, true);
        }
        p6fVar.zzb = sifVar;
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
        int m = n2f.m(i) * size;
        if (list instanceof gaf) {
            gaf gafVar = (gaf) list;
            while (i2 < size) {
                Object e = gafVar.e(i2);
                if (e instanceof u1f) {
                    int i3 = ((u1f) e).i();
                    m = m0c.A(i3, i3, m);
                } else {
                    m = n2f.f((String) e) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof u1f) {
                int i4 = ((u1f) obj).i();
                m = m0c.A(i4, i4, m);
            } else {
                m = n2f.f((String) obj) + m;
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
        if (list instanceof taf) {
            taf tafVar = (taf) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += n2f.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, dgd dgdVar) {
        if (list != null && !list.isEmpty()) {
            dgdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                n2f n2fVar = (n2f) dgdVar.b;
                u1f u1fVar = (u1f) list.get(i2);
                n2fVar.c(i, 2);
                n2fVar.g(u1fVar.i());
                n2fVar.k(u1fVar.b, u1fVar.m(), u1fVar.i());
            }
        }
    }

    public static void m(int i, List list, dgd dgdVar, zff zffVar) {
        if (list != null && !list.isEmpty()) {
            dgdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                dgdVar.g(i, list.get(i2), zffVar);
            }
        }
    }

    public static void n(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            int i2 = 0;
            if (z) {
                n2fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                n2fVar.g(i3);
                while (i2 < list.size()) {
                    n2fVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                n2fVar.c(i, 5);
                n2fVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = n2f.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((u1f) list.get(i2)).i();
            m = m0c.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof taf) {
                xu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += n2f.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += n2f.o(((Long) list.get(i3)).longValue());
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    n2fVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                n2fVar.c(i, 0);
                n2fVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y6f) {
            y6f y6fVar = (y6f) list;
            int i2 = 0;
            while (i < size) {
                y6fVar.j(i);
                i2 += n2f.p(y6fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += n2f.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += n2f.o(((Long) list.get(i3)).longValue());
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    n2fVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                n2fVar.c(i, 0);
                n2fVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y6f) {
            y6f y6fVar = (y6f) list;
            int i2 = 0;
            while (i < size) {
                y6fVar.j(i);
                i2 += n2f.p(y6fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += n2f.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            if (z) {
                n2fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += n2f.o((longValue << 1) ^ (longValue >> 63));
                }
                n2fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    n2fVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                n2fVar.c(i, 0);
                n2fVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y6f) {
            y6f y6fVar = (y6f) list;
            int i2 = 0;
            while (i < size) {
                y6fVar.j(i);
                i2 += n2f.t(y6fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += n2f.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            int i2 = 0;
            if (z) {
                n2fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                n2fVar.g(i3);
                while (i2 < list.size()) {
                    n2fVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                n2fVar.c(i, 1);
                n2fVar.j(longValue);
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
        if (list instanceof y6f) {
            y6f y6fVar = (y6f) list;
            int i2 = 0;
            while (i < size) {
                y6fVar.j(i);
                int i3 = y6fVar.b[i];
                i2 += n2f.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += n2f.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, dgd dgdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            n2f n2fVar = (n2f) dgdVar.b;
            int i2 = 0;
            if (z) {
                n2fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                n2fVar.g(i3);
                while (i2 < list.size()) {
                    n2fVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                n2fVar.c(i, 1);
                n2fVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return n2f.v(i) * size;
    }
}
