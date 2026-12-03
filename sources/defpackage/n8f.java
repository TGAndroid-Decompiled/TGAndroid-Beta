package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class n8f {
    public static final Class a;
    public static final uaf b;
    public static final uaf c;
    public static final uaf d;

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

    public static void B(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sue.p(((Integer) list.get(i3)).intValue());
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sueVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                sueVar.c(i, 0);
                sueVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return sue.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sue.t(((Integer) list.get(i3)).intValue());
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sueVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                sueVar.c(i, 0);
                sueVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += sue.t((intValue << 1) ^ (intValue >> 31));
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    sueVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                sueVar.c(i, 0);
                sueVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            int i2 = 0;
            if (z) {
                sueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                sueVar.g(i3);
                while (i2 < list.size()) {
                    sueVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                sueVar.c(i, 5);
                sueVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            int i2 = 0;
            if (z) {
                sueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                sueVar.g(i3);
                while (i2 < list.size()) {
                    sueVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                sueVar.c(i, 5);
                sueVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sue.p(((Integer) list.get(i3)).intValue());
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sueVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                sueVar.c(i, 0);
                sueVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sueVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                sueVar.c(i, 0);
                sueVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, e8f e8fVar) {
        xoe xoeVar = (xoe) obj;
        int t = sue.t(i << 3);
        int c2 = xoeVar.c();
        if (c2 == -1) {
            c2 = e8fVar.zzb(xoeVar);
            xoeVar.b(c2);
        }
        return ttb.A(c2, c2, t);
    }

    public static int b(int i, List list, e8f e8fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = sue.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            xoe xoeVar = (xoe) list.get(i2);
            int c2 = xoeVar.c();
            if (c2 == -1) {
                c2 = e8fVar.zzb(xoeVar);
                xoeVar.b(c2);
            }
            m = ttb.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y2f) {
            y2f y2fVar = (y2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sue.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static uaf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (uaf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, xc9 xc9Var) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            byte[] bArr = sueVar.b;
            if (list instanceof l2f) {
                l2f l2fVar = (l2f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = l2fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        sueVar.c(i, 2);
                        int i3 = sueVar.d;
                        try {
                            int t = sue.t(str.length() * 3);
                            int t2 = sue.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                sueVar.d = i4;
                                int b2 = ybf.a.b(str, bArr, i4, sueVar.e());
                                sueVar.d = i3;
                                sueVar.g((b2 - i3) - t2);
                                sueVar.d = b2;
                            } else {
                                sueVar.g(ybf.a(str));
                                sueVar.d = ybf.a.b(str, bArr, sueVar.d, sueVar.e());
                            }
                        } catch (hcf e) {
                            sueVar.d = i3;
                            sue.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(nze.a);
                            try {
                                sueVar.g(bytes.length);
                                sueVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new tue(e2);
                            } catch (tue e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new tue(e4);
                        }
                    } else {
                        zte zteVar = (zte) d2;
                        sueVar.c(i, 2);
                        sueVar.g(zteVar.i());
                        sueVar.k(zteVar.b, zteVar.m(), zteVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                sueVar.c(i, 2);
                int i6 = sueVar.d;
                try {
                    int t3 = sue.t(str2.length() * 3);
                    int t4 = sue.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        sueVar.d = i7;
                        int b3 = ybf.a.b(str2, bArr, i7, sueVar.e());
                        sueVar.d = i6;
                        sueVar.g((b3 - i6) - t4);
                        sueVar.d = b3;
                    } else {
                        sueVar.g(ybf.a(str2));
                        sueVar.d = ybf.a.b(str2, bArr, sueVar.d, sueVar.e());
                    }
                } catch (hcf e5) {
                    sueVar.d = i6;
                    sue.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(nze.a);
                    try {
                        sueVar.g(bytes2.length);
                        sueVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new tue(e6);
                    } catch (tue e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new tue(e8);
                }
            }
        }
    }

    public static void f(int i, List list, xc9 xc9Var, e8f e8fVar) {
        if (list != null && !list.isEmpty()) {
            xc9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                xc9Var.r(i, list.get(i2), e8fVar);
            }
        }
    }

    public static void g(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            int i2 = 0;
            if (z) {
                sueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                sueVar.g(i3);
                while (i2 < list.size()) {
                    sueVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                sueVar.c(i, 1);
                sueVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(uaf uafVar, uye uyeVar, uye uyeVar2) {
        uafVar.getClass();
        yaf yafVar = uyeVar.zzb;
        yaf yafVar2 = uyeVar2.zzb;
        if (!yafVar2.equals(yaf.f)) {
            int i = yafVar.a + yafVar2.a;
            int[] copyOf = Arrays.copyOf(yafVar.b, i);
            System.arraycopy(yafVar2.b, 0, copyOf, yafVar.a, yafVar2.a);
            Object[] copyOf2 = Arrays.copyOf(yafVar.c, i);
            System.arraycopy(yafVar2.c, 0, copyOf2, yafVar.a, yafVar2.a);
            yafVar = new yaf(i, copyOf, copyOf2, true);
        }
        uyeVar.zzb = yafVar;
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
        int m = sue.m(i) * size;
        if (list instanceof l2f) {
            l2f l2fVar = (l2f) list;
            while (i2 < size) {
                Object d2 = l2fVar.d(i2);
                if (d2 instanceof zte) {
                    int i3 = ((zte) d2).i();
                    m = ttb.A(i3, i3, m);
                } else {
                    m = sue.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof zte) {
                int i4 = ((zte) obj).i();
                m = ttb.A(i4, i4, m);
            } else {
                m = sue.f((String) obj) + m;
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
        if (list instanceof y2f) {
            y2f y2fVar = (y2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sue.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, xc9 xc9Var) {
        if (list != null && !list.isEmpty()) {
            xc9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                sue sueVar = (sue) xc9Var.b;
                zte zteVar = (zte) list.get(i2);
                sueVar.c(i, 2);
                sueVar.g(zteVar.i());
                sueVar.k(zteVar.b, zteVar.m(), zteVar.i());
            }
        }
    }

    public static void m(int i, List list, xc9 xc9Var, e8f e8fVar) {
        if (list != null && !list.isEmpty()) {
            xc9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                xc9Var.t(i, list.get(i2), e8fVar);
            }
        }
    }

    public static void n(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            int i2 = 0;
            if (z) {
                sueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                sueVar.g(i3);
                while (i2 < list.size()) {
                    sueVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                sueVar.c(i, 5);
                sueVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = sue.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((zte) list.get(i2)).i();
            m = ttb.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof y2f) {
                wt2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += sue.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sue.o(((Long) list.get(i3)).longValue());
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sueVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                sueVar.c(i, 0);
                sueVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dze) {
            dze dzeVar = (dze) list;
            int i2 = 0;
            while (i < size) {
                dzeVar.j(i);
                i2 += sue.p(dzeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += sue.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += sue.o(((Long) list.get(i3)).longValue());
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    sueVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                sueVar.c(i, 0);
                sueVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dze) {
            dze dzeVar = (dze) list;
            int i2 = 0;
            while (i < size) {
                dzeVar.j(i);
                i2 += sue.p(dzeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += sue.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            if (z) {
                sueVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += sue.o((longValue << 1) ^ (longValue >> 63));
                }
                sueVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    sueVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                sueVar.c(i, 0);
                sueVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dze) {
            dze dzeVar = (dze) list;
            int i2 = 0;
            while (i < size) {
                dzeVar.j(i);
                i2 += sue.t(dzeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += sue.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            int i2 = 0;
            if (z) {
                sueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                sueVar.g(i3);
                while (i2 < list.size()) {
                    sueVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                sueVar.c(i, 1);
                sueVar.j(longValue);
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
        if (list instanceof dze) {
            dze dzeVar = (dze) list;
            int i2 = 0;
            while (i < size) {
                dzeVar.j(i);
                int i3 = dzeVar.b[i];
                i2 += sue.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += sue.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, xc9 xc9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            sue sueVar = (sue) xc9Var.b;
            int i2 = 0;
            if (z) {
                sueVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                sueVar.g(i3);
                while (i2 < list.size()) {
                    sueVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                sueVar.c(i, 1);
                sueVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return sue.v(i) * size;
    }
}
