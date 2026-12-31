package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class oai {
    public static final Class a;
    public static final uci b;
    public static final uci c;
    public static final uci d;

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

    public static void B(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += uwh.p(((Integer) list.get(i3)).intValue());
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uwhVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                uwhVar.c(i, 0);
                uwhVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return uwh.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += uwh.t(((Integer) list.get(i3)).intValue());
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uwhVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                uwhVar.c(i, 0);
                uwhVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += uwh.t((intValue << 1) ^ (intValue >> 31));
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    uwhVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                uwhVar.c(i, 0);
                uwhVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            int i2 = 0;
            if (z) {
                uwhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                uwhVar.g(i3);
                while (i2 < list.size()) {
                    uwhVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                uwhVar.c(i, 5);
                uwhVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            int i2 = 0;
            if (z) {
                uwhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                uwhVar.g(i3);
                while (i2 < list.size()) {
                    uwhVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                uwhVar.c(i, 5);
                uwhVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += uwh.p(((Integer) list.get(i3)).intValue());
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uwhVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                uwhVar.c(i, 0);
                uwhVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uwhVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                uwhVar.c(i, 0);
                uwhVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, gai gaiVar) {
        zqh zqhVar = (zqh) obj;
        int t = uwh.t(i << 3);
        int c2 = zqhVar.c();
        if (c2 == -1) {
            c2 = gaiVar.zzb(zqhVar);
            zqhVar.b(c2);
        }
        return emg.p(c2, c2, t);
    }

    public static int b(int i, List list, gai gaiVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = uwh.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            zqh zqhVar = (zqh) list.get(i2);
            int c2 = zqhVar.c();
            if (c2 == -1) {
                c2 = gaiVar.zzb(zqhVar);
                zqhVar.b(c2);
            }
            m = emg.p(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a5i) {
            a5i a5iVar = (a5i) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += uwh.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static uci d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (uci) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, kig kigVar) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            byte[] bArr = uwhVar.b;
            if (list instanceof n4i) {
                n4i n4iVar = (n4i) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object e = n4iVar.e(i2);
                    if (e instanceof String) {
                        String str = (String) e;
                        uwhVar.c(i, 2);
                        int i3 = uwhVar.d;
                        try {
                            int t = uwh.t(str.length() * 3);
                            int t2 = uwh.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                uwhVar.d = i4;
                                int b2 = zdi.a.b(str, bArr, i4, uwhVar.e());
                                uwhVar.d = i3;
                                uwhVar.g((b2 - i3) - t2);
                                uwhVar.d = b2;
                            } else {
                                uwhVar.g(zdi.a(str));
                                uwhVar.d = zdi.a.b(str, bArr, uwhVar.d, uwhVar.e());
                            }
                        } catch (hei e2) {
                            uwhVar.d = i3;
                            uwh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(p1i.a);
                            try {
                                uwhVar.g(bytes.length);
                                uwhVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e3) {
                                throw new vwh(e3);
                            } catch (vwh e4) {
                                throw e4;
                            }
                        } catch (IndexOutOfBoundsException e5) {
                            throw new vwh(e5);
                        }
                    } else {
                        bwh bwhVar = (bwh) e;
                        uwhVar.c(i, 2);
                        uwhVar.g(bwhVar.g());
                        uwhVar.k(bwhVar.b, bwhVar.m(), bwhVar.g());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                uwhVar.c(i, 2);
                int i6 = uwhVar.d;
                try {
                    int t3 = uwh.t(str2.length() * 3);
                    int t4 = uwh.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        uwhVar.d = i7;
                        int b3 = zdi.a.b(str2, bArr, i7, uwhVar.e());
                        uwhVar.d = i6;
                        uwhVar.g((b3 - i6) - t4);
                        uwhVar.d = b3;
                    } else {
                        uwhVar.g(zdi.a(str2));
                        uwhVar.d = zdi.a.b(str2, bArr, uwhVar.d, uwhVar.e());
                    }
                } catch (hei e6) {
                    uwhVar.d = i6;
                    uwh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(p1i.a);
                    try {
                        uwhVar.g(bytes2.length);
                        uwhVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new vwh(e7);
                    } catch (vwh e8) {
                        throw e8;
                    }
                } catch (IndexOutOfBoundsException e9) {
                    throw new vwh(e9);
                }
            }
        }
    }

    public static void f(int i, List list, kig kigVar, gai gaiVar) {
        if (list != null && !list.isEmpty()) {
            kigVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                kigVar.a(i, list.get(i2), gaiVar);
            }
        }
    }

    public static void g(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            int i2 = 0;
            if (z) {
                uwhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                uwhVar.g(i3);
                while (i2 < list.size()) {
                    uwhVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                uwhVar.c(i, 1);
                uwhVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(uci uciVar, w0i w0iVar, w0i w0iVar2) {
        uciVar.getClass();
        yci yciVar = w0iVar.zzb;
        yci yciVar2 = w0iVar2.zzb;
        if (!yciVar2.equals(yci.f)) {
            int i = yciVar.a + yciVar2.a;
            int[] copyOf = Arrays.copyOf(yciVar.b, i);
            System.arraycopy(yciVar2.b, 0, copyOf, yciVar.a, yciVar2.a);
            Object[] copyOf2 = Arrays.copyOf(yciVar.c, i);
            System.arraycopy(yciVar2.c, 0, copyOf2, yciVar.a, yciVar2.a);
            yciVar = new yci(i, copyOf, copyOf2, true);
        }
        w0iVar.zzb = yciVar;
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
        int m = uwh.m(i) * size;
        if (list instanceof n4i) {
            n4i n4iVar = (n4i) list;
            while (i2 < size) {
                Object e = n4iVar.e(i2);
                if (e instanceof bwh) {
                    int g = ((bwh) e).g();
                    m = emg.p(g, g, m);
                } else {
                    m = uwh.f((String) e) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof bwh) {
                int g2 = ((bwh) obj).g();
                m = emg.p(g2, g2, m);
            } else {
                m = uwh.f((String) obj) + m;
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
        if (list instanceof a5i) {
            a5i a5iVar = (a5i) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += uwh.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, kig kigVar) {
        if (list != null && !list.isEmpty()) {
            kigVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                uwh uwhVar = (uwh) kigVar.b;
                bwh bwhVar = (bwh) list.get(i2);
                uwhVar.c(i, 2);
                uwhVar.g(bwhVar.g());
                uwhVar.k(bwhVar.b, bwhVar.m(), bwhVar.g());
            }
        }
    }

    public static void m(int i, List list, kig kigVar, gai gaiVar) {
        if (list != null && !list.isEmpty()) {
            kigVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                kigVar.c(i, list.get(i2), gaiVar);
            }
        }
    }

    public static void n(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            int i2 = 0;
            if (z) {
                uwhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                uwhVar.g(i3);
                while (i2 < list.size()) {
                    uwhVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                uwhVar.c(i, 5);
                uwhVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = uwh.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((bwh) list.get(i2)).g();
            m = emg.p(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof a5i) {
                os2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += uwh.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += uwh.o(((Long) list.get(i3)).longValue());
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uwhVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                uwhVar.c(i, 0);
                uwhVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f1i) {
            f1i f1iVar = (f1i) list;
            int i2 = 0;
            while (i < size) {
                f1iVar.h(i);
                i2 += uwh.p(f1iVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += uwh.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += uwh.o(((Long) list.get(i3)).longValue());
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    uwhVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                uwhVar.c(i, 0);
                uwhVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f1i) {
            f1i f1iVar = (f1i) list;
            int i2 = 0;
            while (i < size) {
                f1iVar.h(i);
                i2 += uwh.p(f1iVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += uwh.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            if (z) {
                uwhVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += uwh.o((longValue << 1) ^ (longValue >> 63));
                }
                uwhVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    uwhVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                uwhVar.c(i, 0);
                uwhVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f1i) {
            f1i f1iVar = (f1i) list;
            int i2 = 0;
            while (i < size) {
                f1iVar.h(i);
                i2 += uwh.t(f1iVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += uwh.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            int i2 = 0;
            if (z) {
                uwhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                uwhVar.g(i3);
                while (i2 < list.size()) {
                    uwhVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                uwhVar.c(i, 1);
                uwhVar.j(longValue);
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
        if (list instanceof f1i) {
            f1i f1iVar = (f1i) list;
            int i2 = 0;
            while (i < size) {
                f1iVar.h(i);
                int i3 = f1iVar.b[i];
                i2 += uwh.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += uwh.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, kig kigVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            uwh uwhVar = (uwh) kigVar.b;
            int i2 = 0;
            if (z) {
                uwhVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                uwhVar.g(i3);
                while (i2 < list.size()) {
                    uwhVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                uwhVar.c(i, 1);
                uwhVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return uwh.v(i) * size;
    }
}
