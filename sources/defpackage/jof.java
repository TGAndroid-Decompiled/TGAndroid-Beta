package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class jof {
    public static final Class a;
    public static final qqf b;
    public static final qqf c;
    public static final qqf d;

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

    public static void B(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += qaf.p(((Integer) list.get(i3)).intValue());
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    qafVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                qafVar.c(i, 0);
                qafVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return qaf.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += qaf.t(((Integer) list.get(i3)).intValue());
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    qafVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                qafVar.c(i, 0);
                qafVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += qaf.t((intValue << 1) ^ (intValue >> 31));
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    qafVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                qafVar.c(i, 0);
                qafVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            int i2 = 0;
            if (z) {
                qafVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                qafVar.g(i3);
                while (i2 < list.size()) {
                    qafVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qafVar.c(i, 5);
                qafVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            int i2 = 0;
            if (z) {
                qafVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                qafVar.g(i3);
                while (i2 < list.size()) {
                    qafVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qafVar.c(i, 5);
                qafVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += qaf.p(((Integer) list.get(i3)).intValue());
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    qafVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                qafVar.c(i, 0);
                qafVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    qafVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                qafVar.c(i, 0);
                qafVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, bof bofVar) {
        v4f v4fVar = (v4f) obj;
        int t = qaf.t(i << 3);
        int c2 = v4fVar.c();
        if (c2 == -1) {
            c2 = bofVar.zzb(v4fVar);
            v4fVar.b(c2);
        }
        return u9e.l(c2, c2, t);
    }

    public static int b(int i, List list, bof bofVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = qaf.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            v4f v4fVar = (v4f) list.get(i2);
            int c2 = v4fVar.c();
            if (c2 == -1) {
                c2 = bofVar.zzb(v4fVar);
                v4fVar.b(c2);
            }
            m = u9e.l(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wif) {
            wif wifVar = (wif) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += qaf.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static qqf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (qqf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, yce yceVar) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            byte[] bArr = qafVar.b;
            if (list instanceof jif) {
                jif jifVar = (jif) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object e = jifVar.e(i2);
                    if (e instanceof String) {
                        String str = (String) e;
                        qafVar.c(i, 2);
                        int i3 = qafVar.d;
                        try {
                            int t = qaf.t(str.length() * 3);
                            int t2 = qaf.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                qafVar.d = i4;
                                int b2 = vrf.a.b(str, bArr, i4, qafVar.e());
                                qafVar.d = i3;
                                qafVar.g((b2 - i3) - t2);
                                qafVar.d = b2;
                            } else {
                                qafVar.g(vrf.a(str));
                                qafVar.d = vrf.a.b(str, bArr, qafVar.d, qafVar.e());
                            }
                        } catch (esf e2) {
                            qafVar.d = i3;
                            qaf.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(lff.a);
                            try {
                                qafVar.g(bytes.length);
                                qafVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e3) {
                                throw new raf(e3);
                            } catch (raf e4) {
                                throw e4;
                            }
                        } catch (IndexOutOfBoundsException e5) {
                            throw new raf(e5);
                        }
                    } else {
                        x9f x9fVar = (x9f) e;
                        qafVar.c(i, 2);
                        qafVar.g(x9fVar.g());
                        qafVar.k(x9fVar.b, x9fVar.m(), x9fVar.g());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                qafVar.c(i, 2);
                int i6 = qafVar.d;
                try {
                    int t3 = qaf.t(str2.length() * 3);
                    int t4 = qaf.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        qafVar.d = i7;
                        int b3 = vrf.a.b(str2, bArr, i7, qafVar.e());
                        qafVar.d = i6;
                        qafVar.g((b3 - i6) - t4);
                        qafVar.d = b3;
                    } else {
                        qafVar.g(vrf.a(str2));
                        qafVar.d = vrf.a.b(str2, bArr, qafVar.d, qafVar.e());
                    }
                } catch (esf e6) {
                    qafVar.d = i6;
                    qaf.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(lff.a);
                    try {
                        qafVar.g(bytes2.length);
                        qafVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new raf(e7);
                    } catch (raf e8) {
                        throw e8;
                    }
                } catch (IndexOutOfBoundsException e9) {
                    throw new raf(e9);
                }
            }
        }
    }

    public static void f(int i, List list, yce yceVar, bof bofVar) {
        if (list != null && !list.isEmpty()) {
            yceVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                yceVar.g(i, list.get(i2), bofVar);
            }
        }
    }

    public static void g(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            int i2 = 0;
            if (z) {
                qafVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                qafVar.g(i3);
                while (i2 < list.size()) {
                    qafVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                qafVar.c(i, 1);
                qafVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(qqf qqfVar, sef sefVar, sef sefVar2) {
        qqfVar.getClass();
        uqf uqfVar = sefVar.zzb;
        uqf uqfVar2 = sefVar2.zzb;
        if (!uqfVar2.equals(uqf.f)) {
            int i = uqfVar.a + uqfVar2.a;
            int[] copyOf = Arrays.copyOf(uqfVar.b, i);
            System.arraycopy(uqfVar2.b, 0, copyOf, uqfVar.a, uqfVar2.a);
            Object[] copyOf2 = Arrays.copyOf(uqfVar.c, i);
            System.arraycopy(uqfVar2.c, 0, copyOf2, uqfVar.a, uqfVar2.a);
            uqfVar = new uqf(i, copyOf, copyOf2, true);
        }
        sefVar.zzb = uqfVar;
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
        int m = qaf.m(i) * size;
        if (list instanceof jif) {
            jif jifVar = (jif) list;
            while (i2 < size) {
                Object e = jifVar.e(i2);
                if (e instanceof x9f) {
                    int g = ((x9f) e).g();
                    m = u9e.l(g, g, m);
                } else {
                    m = qaf.f((String) e) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof x9f) {
                int g2 = ((x9f) obj).g();
                m = u9e.l(g2, g2, m);
            } else {
                m = qaf.f((String) obj) + m;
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
        if (list instanceof wif) {
            wif wifVar = (wif) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += qaf.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, yce yceVar) {
        if (list != null && !list.isEmpty()) {
            yceVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                qaf qafVar = (qaf) yceVar.b;
                x9f x9fVar = (x9f) list.get(i2);
                qafVar.c(i, 2);
                qafVar.g(x9fVar.g());
                qafVar.k(x9fVar.b, x9fVar.m(), x9fVar.g());
            }
        }
    }

    public static void m(int i, List list, yce yceVar, bof bofVar) {
        if (list != null && !list.isEmpty()) {
            yceVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                yceVar.i(i, list.get(i2), bofVar);
            }
        }
    }

    public static void n(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            int i2 = 0;
            if (z) {
                qafVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                qafVar.g(i3);
                while (i2 < list.size()) {
                    qafVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                qafVar.c(i, 5);
                qafVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = qaf.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((x9f) list.get(i2)).g();
            m = u9e.l(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof wif) {
                yw2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += qaf.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += qaf.o(((Long) list.get(i3)).longValue());
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    qafVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                qafVar.c(i, 0);
                qafVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bff) {
            bff bffVar = (bff) list;
            int i2 = 0;
            while (i < size) {
                bffVar.h(i);
                i2 += qaf.p(bffVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += qaf.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += qaf.o(((Long) list.get(i3)).longValue());
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    qafVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                qafVar.c(i, 0);
                qafVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bff) {
            bff bffVar = (bff) list;
            int i2 = 0;
            while (i < size) {
                bffVar.h(i);
                i2 += qaf.p(bffVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += qaf.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            if (z) {
                qafVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += qaf.o((longValue << 1) ^ (longValue >> 63));
                }
                qafVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    qafVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                qafVar.c(i, 0);
                qafVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bff) {
            bff bffVar = (bff) list;
            int i2 = 0;
            while (i < size) {
                bffVar.h(i);
                i2 += qaf.t(bffVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += qaf.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            int i2 = 0;
            if (z) {
                qafVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                qafVar.g(i3);
                while (i2 < list.size()) {
                    qafVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                qafVar.c(i, 1);
                qafVar.j(longValue);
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
        if (list instanceof bff) {
            bff bffVar = (bff) list;
            int i2 = 0;
            while (i < size) {
                bffVar.h(i);
                int i3 = bffVar.b[i];
                i2 += qaf.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += qaf.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, yce yceVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            qaf qafVar = (qaf) yceVar.b;
            int i2 = 0;
            if (z) {
                qafVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                qafVar.g(i3);
                while (i2 < list.size()) {
                    qafVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                qafVar.c(i, 1);
                qafVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return qaf.v(i) * size;
    }
}
