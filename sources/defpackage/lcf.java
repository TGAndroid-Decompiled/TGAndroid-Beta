package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class lcf {
    public static final Class a;
    public static final sef b;
    public static final sef c;
    public static final sef d;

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

    public static void B(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rye.p(((Integer) list.get(i3)).intValue());
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ryeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                ryeVar.c(i, 0);
                ryeVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return rye.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rye.t(((Integer) list.get(i3)).intValue());
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ryeVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                ryeVar.c(i, 0);
                ryeVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += rye.t((intValue << 1) ^ (intValue >> 31));
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    ryeVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                ryeVar.c(i, 0);
                ryeVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            int i2 = 0;
            if (z) {
                ryeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                ryeVar.g(i3);
                while (i2 < list.size()) {
                    ryeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ryeVar.c(i, 5);
                ryeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            int i2 = 0;
            if (z) {
                ryeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                ryeVar.g(i3);
                while (i2 < list.size()) {
                    ryeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ryeVar.c(i, 5);
                ryeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rye.p(((Integer) list.get(i3)).intValue());
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ryeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                ryeVar.c(i, 0);
                ryeVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ryeVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                ryeVar.c(i, 0);
                ryeVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, dcf dcfVar) {
        wse wseVar = (wse) obj;
        int t = rye.t(i << 3);
        int c2 = wseVar.c();
        if (c2 == -1) {
            c2 = dcfVar.zzb(wseVar);
            wseVar.b(c2);
        }
        return c4c.A(c2, c2, t);
    }

    public static int b(int i, List list, dcf dcfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = rye.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            wse wseVar = (wse) list.get(i2);
            int c2 = wseVar.c();
            if (c2 == -1) {
                c2 = dcfVar.zzb(wseVar);
                wseVar.b(c2);
            }
            m = c4c.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof x6f) {
            x6f x6fVar = (x6f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rye.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static sef d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (sef) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, mid midVar) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            byte[] bArr = ryeVar.b;
            if (list instanceof k6f) {
                k6f k6fVar = (k6f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = k6fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        ryeVar.c(i, 2);
                        int i3 = ryeVar.d;
                        try {
                            int t = rye.t(str.length() * 3);
                            int t2 = rye.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                ryeVar.d = i4;
                                int b2 = xff.a.b(str, bArr, i4, ryeVar.e());
                                ryeVar.d = i3;
                                ryeVar.g((b2 - i3) - t2);
                                ryeVar.d = b2;
                            } else {
                                ryeVar.g(xff.a(str));
                                ryeVar.d = xff.a.b(str, bArr, ryeVar.d, ryeVar.e());
                            }
                        } catch (fgf e) {
                            ryeVar.d = i3;
                            rye.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(m3f.a);
                            try {
                                ryeVar.g(bytes.length);
                                ryeVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new sye(e2);
                            } catch (sye e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new sye(e4);
                        }
                    } else {
                        yxe yxeVar = (yxe) d2;
                        ryeVar.c(i, 2);
                        ryeVar.g(yxeVar.i());
                        ryeVar.k(yxeVar.b, yxeVar.m(), yxeVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                ryeVar.c(i, 2);
                int i6 = ryeVar.d;
                try {
                    int t3 = rye.t(str2.length() * 3);
                    int t4 = rye.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        ryeVar.d = i7;
                        int b3 = xff.a.b(str2, bArr, i7, ryeVar.e());
                        ryeVar.d = i6;
                        ryeVar.g((b3 - i6) - t4);
                        ryeVar.d = b3;
                    } else {
                        ryeVar.g(xff.a(str2));
                        ryeVar.d = xff.a.b(str2, bArr, ryeVar.d, ryeVar.e());
                    }
                } catch (fgf e5) {
                    ryeVar.d = i6;
                    rye.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(m3f.a);
                    try {
                        ryeVar.g(bytes2.length);
                        ryeVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new sye(e6);
                    } catch (sye e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new sye(e8);
                }
            }
        }
    }

    public static void f(int i, List list, mid midVar, dcf dcfVar) {
        if (list != null && !list.isEmpty()) {
            midVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                midVar.h(i, list.get(i2), dcfVar);
            }
        }
    }

    public static void g(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            int i2 = 0;
            if (z) {
                ryeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                ryeVar.g(i3);
                while (i2 < list.size()) {
                    ryeVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                ryeVar.c(i, 1);
                ryeVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(sef sefVar, t2f t2fVar, t2f t2fVar2) {
        sefVar.getClass();
        wef wefVar = t2fVar.zzb;
        wef wefVar2 = t2fVar2.zzb;
        if (!wefVar2.equals(wef.f)) {
            int i = wefVar.a + wefVar2.a;
            int[] copyOf = Arrays.copyOf(wefVar.b, i);
            System.arraycopy(wefVar2.b, 0, copyOf, wefVar.a, wefVar2.a);
            Object[] copyOf2 = Arrays.copyOf(wefVar.c, i);
            System.arraycopy(wefVar2.c, 0, copyOf2, wefVar.a, wefVar2.a);
            wefVar = new wef(i, copyOf, copyOf2, true);
        }
        t2fVar.zzb = wefVar;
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
        int m = rye.m(i) * size;
        if (list instanceof k6f) {
            k6f k6fVar = (k6f) list;
            while (i2 < size) {
                Object d2 = k6fVar.d(i2);
                if (d2 instanceof yxe) {
                    int i3 = ((yxe) d2).i();
                    m = c4c.A(i3, i3, m);
                } else {
                    m = rye.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof yxe) {
                int i4 = ((yxe) obj).i();
                m = c4c.A(i4, i4, m);
            } else {
                m = rye.f((String) obj) + m;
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
        if (list instanceof x6f) {
            x6f x6fVar = (x6f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rye.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, mid midVar) {
        if (list != null && !list.isEmpty()) {
            midVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                rye ryeVar = (rye) midVar.b;
                yxe yxeVar = (yxe) list.get(i2);
                ryeVar.c(i, 2);
                ryeVar.g(yxeVar.i());
                ryeVar.k(yxeVar.b, yxeVar.m(), yxeVar.i());
            }
        }
    }

    public static void m(int i, List list, mid midVar, dcf dcfVar) {
        if (list != null && !list.isEmpty()) {
            midVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                midVar.k(i, list.get(i2), dcfVar);
            }
        }
    }

    public static void n(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            int i2 = 0;
            if (z) {
                ryeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                ryeVar.g(i3);
                while (i2 < list.size()) {
                    ryeVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                ryeVar.c(i, 5);
                ryeVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = rye.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((yxe) list.get(i2)).i();
            m = c4c.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof x6f) {
                zu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += rye.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rye.o(((Long) list.get(i3)).longValue());
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ryeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                ryeVar.c(i, 0);
                ryeVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c3f) {
            c3f c3fVar = (c3f) list;
            int i2 = 0;
            while (i < size) {
                c3fVar.j(i);
                i2 += rye.p(c3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += rye.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rye.o(((Long) list.get(i3)).longValue());
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ryeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                ryeVar.c(i, 0);
                ryeVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c3f) {
            c3f c3fVar = (c3f) list;
            int i2 = 0;
            while (i < size) {
                c3fVar.j(i);
                i2 += rye.p(c3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += rye.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            if (z) {
                ryeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += rye.o((longValue << 1) ^ (longValue >> 63));
                }
                ryeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    ryeVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                ryeVar.c(i, 0);
                ryeVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c3f) {
            c3f c3fVar = (c3f) list;
            int i2 = 0;
            while (i < size) {
                c3fVar.j(i);
                i2 += rye.t(c3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += rye.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            int i2 = 0;
            if (z) {
                ryeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                ryeVar.g(i3);
                while (i2 < list.size()) {
                    ryeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ryeVar.c(i, 1);
                ryeVar.j(longValue);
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
        if (list instanceof c3f) {
            c3f c3fVar = (c3f) list;
            int i2 = 0;
            while (i < size) {
                c3fVar.j(i);
                int i3 = c3fVar.b[i];
                i2 += rye.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += rye.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, mid midVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rye ryeVar = (rye) midVar.b;
            int i2 = 0;
            if (z) {
                ryeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                ryeVar.g(i3);
                while (i2 < list.size()) {
                    ryeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ryeVar.c(i, 1);
                ryeVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return rye.v(i) * size;
    }
}
