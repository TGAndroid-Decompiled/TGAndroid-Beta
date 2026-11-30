package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class l6f {
    public static final Class a;
    public static final s8f b;
    public static final s8f c;
    public static final s8f d;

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

    public static void B(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sse.p(((Integer) list.get(i3)).intValue());
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sseVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                sseVar.c(i, 0);
                sseVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return sse.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sse.t(((Integer) list.get(i3)).intValue());
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sseVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                sseVar.c(i, 0);
                sseVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += sse.t((intValue << 1) ^ (intValue >> 31));
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    sseVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                sseVar.c(i, 0);
                sseVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            int i2 = 0;
            if (z) {
                sseVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                sseVar.g(i3);
                while (i2 < list.size()) {
                    sseVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                sseVar.c(i, 5);
                sseVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            int i2 = 0;
            if (z) {
                sseVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                sseVar.g(i3);
                while (i2 < list.size()) {
                    sseVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                sseVar.c(i, 5);
                sseVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sse.p(((Integer) list.get(i3)).intValue());
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sseVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                sseVar.c(i, 0);
                sseVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sseVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                sseVar.c(i, 0);
                sseVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, d6f d6fVar) {
        wme wmeVar = (wme) obj;
        int t = sse.t(i << 3);
        int c2 = wmeVar.c();
        if (c2 == -1) {
            c2 = d6fVar.zzb(wmeVar);
            wmeVar.b(c2);
        }
        return rse.a(c2, c2, t);
    }

    public static int b(int i, List list, d6f d6fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = sse.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            wme wmeVar = (wme) list.get(i2);
            int c2 = wmeVar.c();
            if (c2 == -1) {
                c2 = d6fVar.zzb(wmeVar);
                wmeVar.b(c2);
            }
            m = rse.a(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0f) {
            y0f y0fVar = (y0f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sse.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static s8f d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (s8f) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, vud vudVar) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            byte[] bArr = sseVar.b;
            if (list instanceof l0f) {
                l0f l0fVar = (l0f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = l0fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        sseVar.c(i, 2);
                        int i3 = sseVar.d;
                        try {
                            int t = sse.t(str.length() * 3);
                            int t2 = sse.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                sseVar.d = i4;
                                int b2 = w9f.a.b(str, bArr, i4, sseVar.e());
                                sseVar.d = i3;
                                sseVar.g((b2 - i3) - t2);
                                sseVar.d = b2;
                            } else {
                                sseVar.g(w9f.a(str));
                                sseVar.d = w9f.a.b(str, bArr, sseVar.d, sseVar.e());
                            }
                        } catch (faf e) {
                            sseVar.d = i3;
                            sse.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(nxe.a);
                            try {
                                sseVar.g(bytes.length);
                                sseVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new tse(e2);
                            } catch (tse e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new tse(e4);
                        }
                    } else {
                        yre yreVar = (yre) d2;
                        sseVar.c(i, 2);
                        sseVar.g(yreVar.i());
                        sseVar.k(yreVar.b, yreVar.m(), yreVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                sseVar.c(i, 2);
                int i6 = sseVar.d;
                try {
                    int t3 = sse.t(str2.length() * 3);
                    int t4 = sse.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        sseVar.d = i7;
                        int b3 = w9f.a.b(str2, bArr, i7, sseVar.e());
                        sseVar.d = i6;
                        sseVar.g((b3 - i6) - t4);
                        sseVar.d = b3;
                    } else {
                        sseVar.g(w9f.a(str2));
                        sseVar.d = w9f.a.b(str2, bArr, sseVar.d, sseVar.e());
                    }
                } catch (faf e5) {
                    sseVar.d = i6;
                    sse.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(nxe.a);
                    try {
                        sseVar.g(bytes2.length);
                        sseVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new tse(e6);
                    } catch (tse e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new tse(e8);
                }
            }
        }
    }

    public static void f(int i, List list, vud vudVar, d6f d6fVar) {
        if (list != null && !list.isEmpty()) {
            vudVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                vudVar.a(i, list.get(i2), d6fVar);
            }
        }
    }

    public static void g(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            int i2 = 0;
            if (z) {
                sseVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                sseVar.g(i3);
                while (i2 < list.size()) {
                    sseVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                sseVar.c(i, 1);
                sseVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(s8f s8fVar, uwe uweVar, uwe uweVar2) {
        s8fVar.getClass();
        w8f w8fVar = uweVar.zzb;
        w8f w8fVar2 = uweVar2.zzb;
        if (!w8fVar2.equals(w8f.f)) {
            int i = w8fVar.a + w8fVar2.a;
            int[] copyOf = Arrays.copyOf(w8fVar.b, i);
            System.arraycopy(w8fVar2.b, 0, copyOf, w8fVar.a, w8fVar2.a);
            Object[] copyOf2 = Arrays.copyOf(w8fVar.c, i);
            System.arraycopy(w8fVar2.c, 0, copyOf2, w8fVar.a, w8fVar2.a);
            w8fVar = new w8f(i, copyOf, copyOf2, true);
        }
        uweVar.zzb = w8fVar;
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
        int m = sse.m(i) * size;
        if (list instanceof l0f) {
            l0f l0fVar = (l0f) list;
            while (i2 < size) {
                Object d2 = l0fVar.d(i2);
                if (d2 instanceof yre) {
                    int i3 = ((yre) d2).i();
                    m = rse.a(i3, i3, m);
                } else {
                    m = sse.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof yre) {
                int i4 = ((yre) obj).i();
                m = rse.a(i4, i4, m);
            } else {
                m = sse.f((String) obj) + m;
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
        if (list instanceof y0f) {
            y0f y0fVar = (y0f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sse.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, vud vudVar) {
        if (list != null && !list.isEmpty()) {
            vudVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                sse sseVar = (sse) vudVar.b;
                yre yreVar = (yre) list.get(i2);
                sseVar.c(i, 2);
                sseVar.g(yreVar.i());
                sseVar.k(yreVar.b, yreVar.m(), yreVar.i());
            }
        }
    }

    public static void m(int i, List list, vud vudVar, d6f d6fVar) {
        if (list != null && !list.isEmpty()) {
            vudVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                vudVar.f(i, list.get(i2), d6fVar);
            }
        }
    }

    public static void n(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            int i2 = 0;
            if (z) {
                sseVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                sseVar.g(i3);
                while (i2 < list.size()) {
                    sseVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                sseVar.c(i, 5);
                sseVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = sse.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((yre) list.get(i2)).i();
            m = rse.a(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof y0f) {
                ls2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += sse.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sse.o(((Long) list.get(i3)).longValue());
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sseVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                sseVar.c(i, 0);
                sseVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dxe) {
            dxe dxeVar = (dxe) list;
            int i2 = 0;
            while (i < size) {
                dxeVar.j(i);
                i2 += sse.p(dxeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += sse.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sse.o(((Long) list.get(i3)).longValue());
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sseVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                sseVar.c(i, 0);
                sseVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dxe) {
            dxe dxeVar = (dxe) list;
            int i2 = 0;
            while (i < size) {
                dxeVar.j(i);
                i2 += sse.p(dxeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += sse.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            if (z) {
                sseVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += sse.o((longValue << 1) ^ (longValue >> 63));
                }
                sseVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    sseVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                sseVar.c(i, 0);
                sseVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dxe) {
            dxe dxeVar = (dxe) list;
            int i2 = 0;
            while (i < size) {
                dxeVar.j(i);
                i2 += sse.t(dxeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += sse.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            int i2 = 0;
            if (z) {
                sseVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                sseVar.g(i3);
                while (i2 < list.size()) {
                    sseVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                sseVar.c(i, 1);
                sseVar.j(longValue);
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
        if (list instanceof dxe) {
            dxe dxeVar = (dxe) list;
            int i2 = 0;
            while (i < size) {
                dxeVar.j(i);
                int i3 = dxeVar.b[i];
                i2 += sse.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += sse.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, vud vudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sse sseVar = (sse) vudVar.b;
            int i2 = 0;
            if (z) {
                sseVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                sseVar.g(i3);
                while (i2 < list.size()) {
                    sseVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                sseVar.c(i, 1);
                sseVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return sse.v(i) * size;
    }
}
