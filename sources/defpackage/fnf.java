package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class fnf {
    public static final Class a;
    public static final mpf b;
    public static final mpf c;
    public static final mpf d;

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

    public static void B(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += m9f.p(((Integer) list.get(i3)).intValue());
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    m9fVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                m9fVar.c(i, 0);
                m9fVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m9f.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += m9f.t(((Integer) list.get(i3)).intValue());
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    m9fVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                m9fVar.c(i, 0);
                m9fVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += m9f.t((intValue << 1) ^ (intValue >> 31));
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    m9fVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                m9fVar.c(i, 0);
                m9fVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            int i2 = 0;
            if (z) {
                m9fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                m9fVar.g(i3);
                while (i2 < list.size()) {
                    m9fVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                m9fVar.c(i, 5);
                m9fVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            int i2 = 0;
            if (z) {
                m9fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                m9fVar.g(i3);
                while (i2 < list.size()) {
                    m9fVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                m9fVar.c(i, 5);
                m9fVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += m9f.p(((Integer) list.get(i3)).intValue());
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    m9fVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                m9fVar.c(i, 0);
                m9fVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    m9fVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                m9fVar.c(i, 0);
                m9fVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, xmf xmfVar) {
        r3f r3fVar = (r3f) obj;
        int t = m9f.t(i << 3);
        int c2 = r3fVar.c();
        if (c2 == -1) {
            c2 = xmfVar.zzb(r3fVar);
            r3fVar.b(c2);
        }
        return mke.i(c2, c2, t);
    }

    public static int b(int i, List list, xmf xmfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = m9f.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            r3f r3fVar = (r3f) list.get(i2);
            int c2 = r3fVar.c();
            if (c2 == -1) {
                c2 = xmfVar.zzb(r3fVar);
                r3fVar.b(c2);
            }
            m = mke.i(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof shf) {
            shf shfVar = (shf) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += m9f.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static mpf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (mpf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, l2f l2fVar) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            byte[] bArr = m9fVar.b;
            if (list instanceof fhf) {
                fhf fhfVar = (fhf) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = fhfVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        m9fVar.c(i, 2);
                        int i3 = m9fVar.d;
                        try {
                            int t = m9f.t(str.length() * 3);
                            int t2 = m9f.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                m9fVar.d = i4;
                                int b2 = rqf.a.b(str, bArr, i4, m9fVar.e());
                                m9fVar.d = i3;
                                m9fVar.g((b2 - i3) - t2);
                                m9fVar.d = b2;
                            } else {
                                m9fVar.g(rqf.a(str));
                                m9fVar.d = rqf.a.b(str, bArr, m9fVar.d, m9fVar.e());
                            }
                        } catch (arf e) {
                            m9fVar.d = i3;
                            m9f.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(hef.a);
                            try {
                                m9fVar.g(bytes.length);
                                m9fVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new n9f(e2);
                            } catch (n9f e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new n9f(e4);
                        }
                    } else {
                        t8f t8fVar = (t8f) d2;
                        m9fVar.c(i, 2);
                        m9fVar.g(t8fVar.g());
                        m9fVar.k(t8fVar.b, t8fVar.m(), t8fVar.g());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                m9fVar.c(i, 2);
                int i6 = m9fVar.d;
                try {
                    int t3 = m9f.t(str2.length() * 3);
                    int t4 = m9f.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        m9fVar.d = i7;
                        int b3 = rqf.a.b(str2, bArr, i7, m9fVar.e());
                        m9fVar.d = i6;
                        m9fVar.g((b3 - i6) - t4);
                        m9fVar.d = b3;
                    } else {
                        m9fVar.g(rqf.a(str2));
                        m9fVar.d = rqf.a.b(str2, bArr, m9fVar.d, m9fVar.e());
                    }
                } catch (arf e5) {
                    m9fVar.d = i6;
                    m9f.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(hef.a);
                    try {
                        m9fVar.g(bytes2.length);
                        m9fVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new n9f(e6);
                    } catch (n9f e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new n9f(e8);
                }
            }
        }
    }

    public static void f(int i, List list, l2f l2fVar, xmf xmfVar) {
        if (list != null && !list.isEmpty()) {
            l2fVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                l2fVar.a(i, list.get(i2), xmfVar);
            }
        }
    }

    public static void g(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            int i2 = 0;
            if (z) {
                m9fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                m9fVar.g(i3);
                while (i2 < list.size()) {
                    m9fVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                m9fVar.c(i, 1);
                m9fVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(mpf mpfVar, odf odfVar, odf odfVar2) {
        mpfVar.getClass();
        qpf qpfVar = odfVar.zzb;
        qpf qpfVar2 = odfVar2.zzb;
        if (!qpfVar2.equals(qpf.f)) {
            int i = qpfVar.a + qpfVar2.a;
            int[] copyOf = Arrays.copyOf(qpfVar.b, i);
            System.arraycopy(qpfVar2.b, 0, copyOf, qpfVar.a, qpfVar2.a);
            Object[] copyOf2 = Arrays.copyOf(qpfVar.c, i);
            System.arraycopy(qpfVar2.c, 0, copyOf2, qpfVar.a, qpfVar2.a);
            qpfVar = new qpf(i, copyOf, copyOf2, true);
        }
        odfVar.zzb = qpfVar;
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
        int m = m9f.m(i) * size;
        if (list instanceof fhf) {
            fhf fhfVar = (fhf) list;
            while (i2 < size) {
                Object d2 = fhfVar.d(i2);
                if (d2 instanceof t8f) {
                    int g = ((t8f) d2).g();
                    m = mke.i(g, g, m);
                } else {
                    m = m9f.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof t8f) {
                int g2 = ((t8f) obj).g();
                m = mke.i(g2, g2, m);
            } else {
                m = m9f.f((String) obj) + m;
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
        if (list instanceof shf) {
            shf shfVar = (shf) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += m9f.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, l2f l2fVar) {
        if (list != null && !list.isEmpty()) {
            l2fVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                m9f m9fVar = (m9f) l2fVar.a;
                t8f t8fVar = (t8f) list.get(i2);
                m9fVar.c(i, 2);
                m9fVar.g(t8fVar.g());
                m9fVar.k(t8fVar.b, t8fVar.m(), t8fVar.g());
            }
        }
    }

    public static void m(int i, List list, l2f l2fVar, xmf xmfVar) {
        if (list != null && !list.isEmpty()) {
            l2fVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                l2fVar.d(i, list.get(i2), xmfVar);
            }
        }
    }

    public static void n(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            int i2 = 0;
            if (z) {
                m9fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                m9fVar.g(i3);
                while (i2 < list.size()) {
                    m9fVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                m9fVar.c(i, 5);
                m9fVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = m9f.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((t8f) list.get(i2)).g();
            m = mke.i(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof shf) {
                xv2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += m9f.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += m9f.o(((Long) list.get(i3)).longValue());
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    m9fVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                m9fVar.c(i, 0);
                m9fVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xdf) {
            xdf xdfVar = (xdf) list;
            int i2 = 0;
            while (i < size) {
                xdfVar.j(i);
                i2 += m9f.p(xdfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += m9f.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += m9f.o(((Long) list.get(i3)).longValue());
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    m9fVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                m9fVar.c(i, 0);
                m9fVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xdf) {
            xdf xdfVar = (xdf) list;
            int i2 = 0;
            while (i < size) {
                xdfVar.j(i);
                i2 += m9f.p(xdfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += m9f.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            if (z) {
                m9fVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += m9f.o((longValue << 1) ^ (longValue >> 63));
                }
                m9fVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    m9fVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                m9fVar.c(i, 0);
                m9fVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xdf) {
            xdf xdfVar = (xdf) list;
            int i2 = 0;
            while (i < size) {
                xdfVar.j(i);
                i2 += m9f.t(xdfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += m9f.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            int i2 = 0;
            if (z) {
                m9fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                m9fVar.g(i3);
                while (i2 < list.size()) {
                    m9fVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                m9fVar.c(i, 1);
                m9fVar.j(longValue);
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
        if (list instanceof xdf) {
            xdf xdfVar = (xdf) list;
            int i2 = 0;
            while (i < size) {
                xdfVar.j(i);
                int i3 = xdfVar.b[i];
                i2 += m9f.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += m9f.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, l2f l2fVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            m9f m9fVar = (m9f) l2fVar.a;
            int i2 = 0;
            if (z) {
                m9fVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                m9fVar.g(i3);
                while (i2 < list.size()) {
                    m9fVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                m9fVar.c(i, 1);
                m9fVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m9f.v(i) * size;
    }
}
