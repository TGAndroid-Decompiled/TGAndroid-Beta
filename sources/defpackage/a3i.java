package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class a3i {
    public static final Class a;
    public static final h5i b;
    public static final h5i c;
    public static final h5i d;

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

    public static void B(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += gph.p(((Integer) list.get(i3)).intValue());
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    gphVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                gphVar.c(i, 0);
                gphVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return gph.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += gph.t(((Integer) list.get(i3)).intValue());
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    gphVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                gphVar.c(i, 0);
                gphVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += gph.t((intValue << 1) ^ (intValue >> 31));
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    gphVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                gphVar.c(i, 0);
                gphVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            int i2 = 0;
            if (z) {
                gphVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                gphVar.g(i3);
                while (i2 < list.size()) {
                    gphVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gphVar.c(i, 5);
                gphVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            int i2 = 0;
            if (z) {
                gphVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                gphVar.g(i3);
                while (i2 < list.size()) {
                    gphVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gphVar.c(i, 5);
                gphVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += gph.p(((Integer) list.get(i3)).intValue());
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    gphVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                gphVar.c(i, 0);
                gphVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    gphVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                gphVar.c(i, 0);
                gphVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, s2i s2iVar) {
        ljh ljhVar = (ljh) obj;
        int t = gph.t(i << 3);
        int c2 = ljhVar.c();
        if (c2 == -1) {
            c2 = s2iVar.zzb(ljhVar);
            ljhVar.b(c2);
        }
        return zkg.m(c2, c2, t);
    }

    public static int b(int i, List list, s2i s2iVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = gph.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            ljh ljhVar = (ljh) list.get(i2);
            int c2 = ljhVar.c();
            if (c2 == -1) {
                c2 = s2iVar.zzb(ljhVar);
                ljhVar.b(c2);
            }
            m = zkg.m(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mxh) {
            mxh mxhVar = (mxh) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gph.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static h5i d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (h5i) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, whe wheVar) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            byte[] bArr = gphVar.b;
            if (list instanceof zwh) {
                zwh zwhVar = (zwh) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object e = zwhVar.e(i2);
                    if (e instanceof String) {
                        String str = (String) e;
                        gphVar.c(i, 2);
                        int i3 = gphVar.d;
                        try {
                            int t = gph.t(str.length() * 3);
                            int t2 = gph.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                gphVar.d = i4;
                                int b2 = l6i.a.b(str, bArr, i4, gphVar.e());
                                gphVar.d = i3;
                                gphVar.g((b2 - i3) - t2);
                                gphVar.d = b2;
                            } else {
                                gphVar.g(l6i.a(str));
                                gphVar.d = l6i.a.b(str, bArr, gphVar.d, gphVar.e());
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            throw new hph(e2);
                        } catch (u6i e3) {
                            gphVar.d = i3;
                            gph.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
                            byte[] bytes = str.getBytes(buh.a);
                            try {
                                gphVar.g(bytes.length);
                                gphVar.k(bytes, 0, bytes.length);
                            } catch (hph e4) {
                                throw e4;
                            } catch (IndexOutOfBoundsException e5) {
                                throw new hph(e5);
                            }
                        }
                    } else {
                        noh nohVar = (noh) e;
                        gphVar.c(i, 2);
                        gphVar.g(nohVar.g());
                        gphVar.k(nohVar.b, nohVar.m(), nohVar.g());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                gphVar.c(i, 2);
                int i6 = gphVar.d;
                try {
                    int t3 = gph.t(str2.length() * 3);
                    int t4 = gph.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        gphVar.d = i7;
                        int b3 = l6i.a.b(str2, bArr, i7, gphVar.e());
                        gphVar.d = i6;
                        gphVar.g((b3 - i6) - t4);
                        gphVar.d = b3;
                    } else {
                        gphVar.g(l6i.a(str2));
                        gphVar.d = l6i.a.b(str2, bArr, gphVar.d, gphVar.e());
                    }
                } catch (IndexOutOfBoundsException e6) {
                    throw new hph(e6);
                } catch (u6i e7) {
                    gphVar.d = i6;
                    gph.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e7);
                    byte[] bytes2 = str2.getBytes(buh.a);
                    try {
                        gphVar.g(bytes2.length);
                        gphVar.k(bytes2, 0, bytes2.length);
                    } catch (hph e8) {
                        throw e8;
                    } catch (IndexOutOfBoundsException e9) {
                        throw new hph(e9);
                    }
                }
            }
        }
    }

    public static void f(int i, List list, whe wheVar, s2i s2iVar) {
        if (list != null && !list.isEmpty()) {
            wheVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                wheVar.f(i, list.get(i2), s2iVar);
            }
        }
    }

    public static void g(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            int i2 = 0;
            if (z) {
                gphVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                gphVar.g(i3);
                while (i2 < list.size()) {
                    gphVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                gphVar.c(i, 1);
                gphVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(h5i h5iVar, ith ithVar, ith ithVar2) {
        h5iVar.getClass();
        k5i k5iVar = ithVar.zzb;
        k5i k5iVar2 = ithVar2.zzb;
        if (!k5iVar2.equals(k5i.f)) {
            int i = k5iVar.a + k5iVar2.a;
            int[] copyOf = Arrays.copyOf(k5iVar.b, i);
            System.arraycopy(k5iVar2.b, 0, copyOf, k5iVar.a, k5iVar2.a);
            Object[] copyOf2 = Arrays.copyOf(k5iVar.c, i);
            System.arraycopy(k5iVar2.c, 0, copyOf2, k5iVar.a, k5iVar2.a);
            k5iVar = new k5i(i, copyOf, copyOf2, true);
        }
        ithVar.zzb = k5iVar;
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
        int m = gph.m(i) * size;
        if (list instanceof zwh) {
            zwh zwhVar = (zwh) list;
            while (i2 < size) {
                Object e = zwhVar.e(i2);
                if (e instanceof noh) {
                    int g = ((noh) e).g();
                    m = zkg.m(g, g, m);
                } else {
                    m = gph.f((String) e) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof noh) {
                int g2 = ((noh) obj).g();
                m = zkg.m(g2, g2, m);
            } else {
                m = gph.f((String) obj) + m;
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
        if (list instanceof mxh) {
            mxh mxhVar = (mxh) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gph.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, whe wheVar) {
        if (list != null && !list.isEmpty()) {
            wheVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                gph gphVar = (gph) wheVar.b;
                noh nohVar = (noh) list.get(i2);
                gphVar.c(i, 2);
                gphVar.g(nohVar.g());
                gphVar.k(nohVar.b, nohVar.m(), nohVar.g());
            }
        }
    }

    public static void m(int i, List list, whe wheVar, s2i s2iVar) {
        if (list != null && !list.isEmpty()) {
            wheVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                wheVar.l(i, list.get(i2), s2iVar);
            }
        }
    }

    public static void n(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            int i2 = 0;
            if (z) {
                gphVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                gphVar.g(i3);
                while (i2 < list.size()) {
                    gphVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                gphVar.c(i, 5);
                gphVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = gph.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((noh) list.get(i2)).g();
            m = zkg.m(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof mxh) {
                eu2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += gph.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += gph.o(((Long) list.get(i3)).longValue());
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    gphVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                gphVar.c(i, 0);
                gphVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof rth) {
            rth rthVar = (rth) list;
            int i2 = 0;
            while (i < size) {
                rthVar.h(i);
                i2 += gph.p(rthVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += gph.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += gph.o(((Long) list.get(i3)).longValue());
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    gphVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                gphVar.c(i, 0);
                gphVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof rth) {
            rth rthVar = (rth) list;
            int i2 = 0;
            while (i < size) {
                rthVar.h(i);
                i2 += gph.p(rthVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += gph.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            if (z) {
                gphVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += gph.o((longValue << 1) ^ (longValue >> 63));
                }
                gphVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    gphVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                gphVar.c(i, 0);
                gphVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof rth) {
            rth rthVar = (rth) list;
            int i2 = 0;
            while (i < size) {
                rthVar.h(i);
                i2 += gph.t(rthVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += gph.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            int i2 = 0;
            if (z) {
                gphVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                gphVar.g(i3);
                while (i2 < list.size()) {
                    gphVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                gphVar.c(i, 1);
                gphVar.j(longValue);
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
        if (list instanceof rth) {
            rth rthVar = (rth) list;
            int i2 = 0;
            while (i < size) {
                rthVar.h(i);
                int i3 = rthVar.b[i];
                i2 += gph.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += gph.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, whe wheVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gph gphVar = (gph) wheVar.b;
            int i2 = 0;
            if (z) {
                gphVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                gphVar.g(i3);
                while (i2 < list.size()) {
                    gphVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                gphVar.c(i, 1);
                gphVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return gph.v(i) * size;
    }
}
