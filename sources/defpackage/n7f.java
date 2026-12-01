package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class n7f {
    public static final Class a;
    public static final u9f b;
    public static final u9f c;
    public static final u9f d;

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

    public static void B(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ute.p(((Integer) list.get(i3)).intValue());
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uteVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                uteVar.c(i, 0);
                uteVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ute.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ute.t(((Integer) list.get(i3)).intValue());
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uteVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                uteVar.c(i, 0);
                uteVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += ute.t((intValue << 1) ^ (intValue >> 31));
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    uteVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                uteVar.c(i, 0);
                uteVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            int i2 = 0;
            if (z) {
                uteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                uteVar.g(i3);
                while (i2 < list.size()) {
                    uteVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                uteVar.c(i, 5);
                uteVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            int i2 = 0;
            if (z) {
                uteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                uteVar.g(i3);
                while (i2 < list.size()) {
                    uteVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                uteVar.c(i, 5);
                uteVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ute.p(((Integer) list.get(i3)).intValue());
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uteVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                uteVar.c(i, 0);
                uteVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uteVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                uteVar.c(i, 0);
                uteVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, f7f f7fVar) {
        yne yneVar = (yne) obj;
        int t = ute.t(i << 3);
        int c2 = yneVar.c();
        if (c2 == -1) {
            c2 = f7fVar.zzb(yneVar);
            yneVar.b(c2);
        }
        return tte.a(c2, c2, t);
    }

    public static int b(int i, List list, f7f f7fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = ute.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            yne yneVar = (yne) list.get(i2);
            int c2 = yneVar.c();
            if (c2 == -1) {
                c2 = f7fVar.zzb(yneVar);
                yneVar.b(c2);
            }
            m = tte.a(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a2f) {
            a2f a2fVar = (a2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ute.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static u9f d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (u9f) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, yed yedVar) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            byte[] bArr = uteVar.b;
            if (list instanceof n1f) {
                n1f n1fVar = (n1f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = n1fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        uteVar.c(i, 2);
                        int i3 = uteVar.d;
                        try {
                            int t = ute.t(str.length() * 3);
                            int t2 = ute.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                uteVar.d = i4;
                                int b2 = yaf.a.b(str, bArr, i4, uteVar.e());
                                uteVar.d = i3;
                                uteVar.g((b2 - i3) - t2);
                                uteVar.d = b2;
                            } else {
                                uteVar.g(yaf.a(str));
                                uteVar.d = yaf.a.b(str, bArr, uteVar.d, uteVar.e());
                            }
                        } catch (hbf e) {
                            uteVar.d = i3;
                            ute.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(pye.a);
                            try {
                                uteVar.g(bytes.length);
                                uteVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new vte(e2);
                            } catch (vte e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new vte(e4);
                        }
                    } else {
                        ate ateVar = (ate) d2;
                        uteVar.c(i, 2);
                        uteVar.g(ateVar.i());
                        uteVar.k(ateVar.b, ateVar.m(), ateVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                uteVar.c(i, 2);
                int i6 = uteVar.d;
                try {
                    int t3 = ute.t(str2.length() * 3);
                    int t4 = ute.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        uteVar.d = i7;
                        int b3 = yaf.a.b(str2, bArr, i7, uteVar.e());
                        uteVar.d = i6;
                        uteVar.g((b3 - i6) - t4);
                        uteVar.d = b3;
                    } else {
                        uteVar.g(yaf.a(str2));
                        uteVar.d = yaf.a.b(str2, bArr, uteVar.d, uteVar.e());
                    }
                } catch (hbf e5) {
                    uteVar.d = i6;
                    ute.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(pye.a);
                    try {
                        uteVar.g(bytes2.length);
                        uteVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new vte(e6);
                    } catch (vte e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new vte(e8);
                }
            }
        }
    }

    public static void f(int i, List list, yed yedVar, f7f f7fVar) {
        if (list != null && !list.isEmpty()) {
            yedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                yedVar.b(i, list.get(i2), f7fVar);
            }
        }
    }

    public static void g(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            int i2 = 0;
            if (z) {
                uteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                uteVar.g(i3);
                while (i2 < list.size()) {
                    uteVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                uteVar.c(i, 1);
                uteVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(u9f u9fVar, wxe wxeVar, wxe wxeVar2) {
        u9fVar.getClass();
        y9f y9fVar = wxeVar.zzb;
        y9f y9fVar2 = wxeVar2.zzb;
        if (!y9fVar2.equals(y9f.f)) {
            int i = y9fVar.a + y9fVar2.a;
            int[] copyOf = Arrays.copyOf(y9fVar.b, i);
            System.arraycopy(y9fVar2.b, 0, copyOf, y9fVar.a, y9fVar2.a);
            Object[] copyOf2 = Arrays.copyOf(y9fVar.c, i);
            System.arraycopy(y9fVar2.c, 0, copyOf2, y9fVar.a, y9fVar2.a);
            y9fVar = new y9f(i, copyOf, copyOf2, true);
        }
        wxeVar.zzb = y9fVar;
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
        int m = ute.m(i) * size;
        if (list instanceof n1f) {
            n1f n1fVar = (n1f) list;
            while (i2 < size) {
                Object d2 = n1fVar.d(i2);
                if (d2 instanceof ate) {
                    int i3 = ((ate) d2).i();
                    m = tte.a(i3, i3, m);
                } else {
                    m = ute.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof ate) {
                int i4 = ((ate) obj).i();
                m = tte.a(i4, i4, m);
            } else {
                m = ute.f((String) obj) + m;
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
        if (list instanceof a2f) {
            a2f a2fVar = (a2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ute.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, yed yedVar) {
        if (list != null && !list.isEmpty()) {
            yedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                ute uteVar = (ute) yedVar.b;
                ate ateVar = (ate) list.get(i2);
                uteVar.c(i, 2);
                uteVar.g(ateVar.i());
                uteVar.k(ateVar.b, ateVar.m(), ateVar.i());
            }
        }
    }

    public static void m(int i, List list, yed yedVar, f7f f7fVar) {
        if (list != null && !list.isEmpty()) {
            yedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                yedVar.d(i, list.get(i2), f7fVar);
            }
        }
    }

    public static void n(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            int i2 = 0;
            if (z) {
                uteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                uteVar.g(i3);
                while (i2 < list.size()) {
                    uteVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                uteVar.c(i, 5);
                uteVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = ute.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((ate) list.get(i2)).i();
            m = tte.a(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof a2f) {
                et2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += ute.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ute.o(((Long) list.get(i3)).longValue());
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uteVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                uteVar.c(i, 0);
                uteVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof fye) {
            fye fyeVar = (fye) list;
            int i2 = 0;
            while (i < size) {
                fyeVar.j(i);
                i2 += ute.p(fyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ute.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += ute.o(((Long) list.get(i3)).longValue());
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uteVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                uteVar.c(i, 0);
                uteVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof fye) {
            fye fyeVar = (fye) list;
            int i2 = 0;
            while (i < size) {
                fyeVar.j(i);
                i2 += ute.p(fyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ute.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            if (z) {
                uteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += ute.o((longValue << 1) ^ (longValue >> 63));
                }
                uteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    uteVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                uteVar.c(i, 0);
                uteVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof fye) {
            fye fyeVar = (fye) list;
            int i2 = 0;
            while (i < size) {
                fyeVar.j(i);
                i2 += ute.t(fyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ute.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            int i2 = 0;
            if (z) {
                uteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                uteVar.g(i3);
                while (i2 < list.size()) {
                    uteVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                uteVar.c(i, 1);
                uteVar.j(longValue);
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
        if (list instanceof fye) {
            fye fyeVar = (fye) list;
            int i2 = 0;
            while (i < size) {
                fyeVar.j(i);
                int i3 = fyeVar.b[i];
                i2 += ute.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += ute.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, yed yedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ute uteVar = (ute) yedVar.b;
            int i2 = 0;
            if (z) {
                uteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                uteVar.g(i3);
                while (i2 < list.size()) {
                    uteVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                uteVar.c(i, 1);
                uteVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ute.v(i) * size;
    }
}
