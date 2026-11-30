package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class t4f {
    public static final Class a;
    public static final a7f b;
    public static final a7f c;
    public static final a7f d;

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

    public static void B(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zqe.p(((Integer) list.get(i3)).intValue());
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zqeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                zqeVar.c(i, 0);
                zqeVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zqe.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zqe.t(((Integer) list.get(i3)).intValue());
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zqeVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                zqeVar.c(i, 0);
                zqeVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += zqe.t((intValue << 1) ^ (intValue >> 31));
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    zqeVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                zqeVar.c(i, 0);
                zqeVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            int i2 = 0;
            if (z) {
                zqeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                zqeVar.g(i3);
                while (i2 < list.size()) {
                    zqeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                zqeVar.c(i, 5);
                zqeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            int i2 = 0;
            if (z) {
                zqeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                zqeVar.g(i3);
                while (i2 < list.size()) {
                    zqeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                zqeVar.c(i, 5);
                zqeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zqe.p(((Integer) list.get(i3)).intValue());
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zqeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                zqeVar.c(i, 0);
                zqeVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zqeVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                zqeVar.c(i, 0);
                zqeVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, l4f l4fVar) {
        ele eleVar = (ele) obj;
        int t = zqe.t(i << 3);
        int c2 = eleVar.c();
        if (c2 == -1) {
            c2 = l4fVar.zzb(eleVar);
            eleVar.b(c2);
        }
        return mqb.A(c2, c2, t);
    }

    public static int b(int i, List list, l4f l4fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = zqe.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            ele eleVar = (ele) list.get(i2);
            int c2 = eleVar.c();
            if (c2 == -1) {
                c2 = l4fVar.zzb(eleVar);
                eleVar.b(c2);
            }
            m = mqb.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fze) {
            fze fzeVar = (fze) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += zqe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static a7f d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (a7f) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, dcd dcdVar) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            byte[] bArr = zqeVar.b;
            if (list instanceof sye) {
                sye syeVar = (sye) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = syeVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        zqeVar.c(i, 2);
                        int i3 = zqeVar.d;
                        try {
                            int t = zqe.t(str.length() * 3);
                            int t2 = zqe.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                zqeVar.d = i4;
                                int b2 = e8f.a.b(str, bArr, i4, zqeVar.e());
                                zqeVar.d = i3;
                                zqeVar.g((b2 - i3) - t2);
                                zqeVar.d = b2;
                            } else {
                                zqeVar.g(e8f.a(str));
                                zqeVar.d = e8f.a.b(str, bArr, zqeVar.d, zqeVar.e());
                            }
                        } catch (IndexOutOfBoundsException e) {
                            throw new are(e);
                        } catch (n8f e2) {
                            zqeVar.d = i3;
                            zqe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(uve.a);
                            try {
                                zqeVar.g(bytes.length);
                                zqeVar.k(bytes, 0, bytes.length);
                            } catch (are e3) {
                                throw e3;
                            } catch (IndexOutOfBoundsException e4) {
                                throw new are(e4);
                            }
                        }
                    } else {
                        gqe gqeVar = (gqe) d2;
                        zqeVar.c(i, 2);
                        zqeVar.g(gqeVar.i());
                        zqeVar.k(gqeVar.b, gqeVar.m(), gqeVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                zqeVar.c(i, 2);
                int i6 = zqeVar.d;
                try {
                    int t3 = zqe.t(str2.length() * 3);
                    int t4 = zqe.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        zqeVar.d = i7;
                        int b3 = e8f.a.b(str2, bArr, i7, zqeVar.e());
                        zqeVar.d = i6;
                        zqeVar.g((b3 - i6) - t4);
                        zqeVar.d = b3;
                    } else {
                        zqeVar.g(e8f.a(str2));
                        zqeVar.d = e8f.a.b(str2, bArr, zqeVar.d, zqeVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new are(e5);
                } catch (n8f e6) {
                    zqeVar.d = i6;
                    zqe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(uve.a);
                    try {
                        zqeVar.g(bytes2.length);
                        zqeVar.k(bytes2, 0, bytes2.length);
                    } catch (are e7) {
                        throw e7;
                    } catch (IndexOutOfBoundsException e8) {
                        throw new are(e8);
                    }
                }
            }
        }
    }

    public static void f(int i, List list, dcd dcdVar, l4f l4fVar) {
        if (list != null && !list.isEmpty()) {
            dcdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                dcdVar.a(i, list.get(i2), l4fVar);
            }
        }
    }

    public static void g(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            int i2 = 0;
            if (z) {
                zqeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                zqeVar.g(i3);
                while (i2 < list.size()) {
                    zqeVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                zqeVar.c(i, 1);
                zqeVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(a7f a7fVar, bve bveVar, bve bveVar2) {
        a7fVar.getClass();
        e7f e7fVar = bveVar.zzb;
        e7f e7fVar2 = bveVar2.zzb;
        if (!e7fVar2.equals(e7f.f)) {
            int i = e7fVar.a + e7fVar2.a;
            int[] copyOf = Arrays.copyOf(e7fVar.b, i);
            System.arraycopy(e7fVar2.b, 0, copyOf, e7fVar.a, e7fVar2.a);
            Object[] copyOf2 = Arrays.copyOf(e7fVar.c, i);
            System.arraycopy(e7fVar2.c, 0, copyOf2, e7fVar.a, e7fVar2.a);
            e7fVar = new e7f(i, copyOf, copyOf2, true);
        }
        bveVar.zzb = e7fVar;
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
        int m = zqe.m(i) * size;
        if (list instanceof sye) {
            sye syeVar = (sye) list;
            while (i2 < size) {
                Object d2 = syeVar.d(i2);
                if (d2 instanceof gqe) {
                    int i3 = ((gqe) d2).i();
                    m = mqb.A(i3, i3, m);
                } else {
                    m = zqe.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof gqe) {
                int i4 = ((gqe) obj).i();
                m = mqb.A(i4, i4, m);
            } else {
                m = zqe.f((String) obj) + m;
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
        if (list instanceof fze) {
            fze fzeVar = (fze) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += zqe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, dcd dcdVar) {
        if (list != null && !list.isEmpty()) {
            dcdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                zqe zqeVar = (zqe) dcdVar.b;
                gqe gqeVar = (gqe) list.get(i2);
                zqeVar.c(i, 2);
                zqeVar.g(gqeVar.i());
                zqeVar.k(gqeVar.b, gqeVar.m(), gqeVar.i());
            }
        }
    }

    public static void m(int i, List list, dcd dcdVar, l4f l4fVar) {
        if (list != null && !list.isEmpty()) {
            dcdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                dcdVar.c(i, list.get(i2), l4fVar);
            }
        }
    }

    public static void n(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            int i2 = 0;
            if (z) {
                zqeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                zqeVar.g(i3);
                while (i2 < list.size()) {
                    zqeVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                zqeVar.c(i, 5);
                zqeVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = zqe.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((gqe) list.get(i2)).i();
            m = mqb.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof fze) {
                ks2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += zqe.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zqe.o(((Long) list.get(i3)).longValue());
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zqeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                zqeVar.c(i, 0);
                zqeVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof kve) {
            kve kveVar = (kve) list;
            int i2 = 0;
            while (i < size) {
                kveVar.j(i);
                i2 += zqe.p(kveVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zqe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += zqe.o(((Long) list.get(i3)).longValue());
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    zqeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                zqeVar.c(i, 0);
                zqeVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof kve) {
            kve kveVar = (kve) list;
            int i2 = 0;
            while (i < size) {
                kveVar.j(i);
                i2 += zqe.p(kveVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zqe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            if (z) {
                zqeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += zqe.o((longValue << 1) ^ (longValue >> 63));
                }
                zqeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    zqeVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                zqeVar.c(i, 0);
                zqeVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof kve) {
            kve kveVar = (kve) list;
            int i2 = 0;
            while (i < size) {
                kveVar.j(i);
                i2 += zqe.t(kveVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zqe.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            int i2 = 0;
            if (z) {
                zqeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                zqeVar.g(i3);
                while (i2 < list.size()) {
                    zqeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                zqeVar.c(i, 1);
                zqeVar.j(longValue);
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
        if (list instanceof kve) {
            kve kveVar = (kve) list;
            int i2 = 0;
            while (i < size) {
                kveVar.j(i);
                int i3 = kveVar.b[i];
                i2 += zqe.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += zqe.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, dcd dcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zqe zqeVar = (zqe) dcdVar.b;
            int i2 = 0;
            if (z) {
                zqeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                zqeVar.g(i3);
                while (i2 < list.size()) {
                    zqeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                zqeVar.c(i, 1);
                zqeVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zqe.v(i) * size;
    }
}
