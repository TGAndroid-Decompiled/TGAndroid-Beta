package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class k7f {
    public static final Class a;
    public static final r9f b;
    public static final r9f c;
    public static final r9f d;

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

    public static void B(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rte.p(((Integer) list.get(i3)).intValue());
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    rteVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                rteVar.c(i, 0);
                rteVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return rte.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rte.t(((Integer) list.get(i3)).intValue());
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    rteVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                rteVar.c(i, 0);
                rteVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += rte.t((intValue << 1) ^ (intValue >> 31));
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    rteVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                rteVar.c(i, 0);
                rteVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            int i2 = 0;
            if (z) {
                rteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                rteVar.g(i3);
                while (i2 < list.size()) {
                    rteVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                rteVar.c(i, 5);
                rteVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            int i2 = 0;
            if (z) {
                rteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                rteVar.g(i3);
                while (i2 < list.size()) {
                    rteVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                rteVar.c(i, 5);
                rteVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rte.p(((Integer) list.get(i3)).intValue());
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    rteVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                rteVar.c(i, 0);
                rteVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    rteVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                rteVar.c(i, 0);
                rteVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, c7f c7fVar) {
        vne vneVar = (vne) obj;
        int t = rte.t(i << 3);
        int c2 = vneVar.c();
        if (c2 == -1) {
            c2 = c7fVar.zzb(vneVar);
            vneVar.b(c2);
        }
        return qte.a(c2, c2, t);
    }

    public static int b(int i, List list, c7f c7fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = rte.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            vne vneVar = (vne) list.get(i2);
            int c2 = vneVar.c();
            if (c2 == -1) {
                c2 = c7fVar.zzb(vneVar);
                vneVar.b(c2);
            }
            m = qte.a(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof x1f) {
            x1f x1fVar = (x1f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rte.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static r9f d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (r9f) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, ved vedVar) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            byte[] bArr = rteVar.b;
            if (list instanceof k1f) {
                k1f k1fVar = (k1f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = k1fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        rteVar.c(i, 2);
                        int i3 = rteVar.d;
                        try {
                            int t = rte.t(str.length() * 3);
                            int t2 = rte.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                rteVar.d = i4;
                                int b2 = vaf.a.b(str, bArr, i4, rteVar.e());
                                rteVar.d = i3;
                                rteVar.g((b2 - i3) - t2);
                                rteVar.d = b2;
                            } else {
                                rteVar.g(vaf.a(str));
                                rteVar.d = vaf.a.b(str, bArr, rteVar.d, rteVar.e());
                            }
                        } catch (ebf e) {
                            rteVar.d = i3;
                            rte.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(mye.a);
                            try {
                                rteVar.g(bytes.length);
                                rteVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new ste(e2);
                            } catch (ste e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new ste(e4);
                        }
                    } else {
                        xse xseVar = (xse) d2;
                        rteVar.c(i, 2);
                        rteVar.g(xseVar.i());
                        rteVar.k(xseVar.b, xseVar.m(), xseVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                rteVar.c(i, 2);
                int i6 = rteVar.d;
                try {
                    int t3 = rte.t(str2.length() * 3);
                    int t4 = rte.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        rteVar.d = i7;
                        int b3 = vaf.a.b(str2, bArr, i7, rteVar.e());
                        rteVar.d = i6;
                        rteVar.g((b3 - i6) - t4);
                        rteVar.d = b3;
                    } else {
                        rteVar.g(vaf.a(str2));
                        rteVar.d = vaf.a.b(str2, bArr, rteVar.d, rteVar.e());
                    }
                } catch (ebf e5) {
                    rteVar.d = i6;
                    rte.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(mye.a);
                    try {
                        rteVar.g(bytes2.length);
                        rteVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new ste(e6);
                    } catch (ste e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new ste(e8);
                }
            }
        }
    }

    public static void f(int i, List list, ved vedVar, c7f c7fVar) {
        if (list != null && !list.isEmpty()) {
            vedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                vedVar.b(i, list.get(i2), c7fVar);
            }
        }
    }

    public static void g(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            int i2 = 0;
            if (z) {
                rteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                rteVar.g(i3);
                while (i2 < list.size()) {
                    rteVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                rteVar.c(i, 1);
                rteVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(r9f r9fVar, txe txeVar, txe txeVar2) {
        r9fVar.getClass();
        v9f v9fVar = txeVar.zzb;
        v9f v9fVar2 = txeVar2.zzb;
        if (!v9fVar2.equals(v9f.f)) {
            int i = v9fVar.a + v9fVar2.a;
            int[] copyOf = Arrays.copyOf(v9fVar.b, i);
            System.arraycopy(v9fVar2.b, 0, copyOf, v9fVar.a, v9fVar2.a);
            Object[] copyOf2 = Arrays.copyOf(v9fVar.c, i);
            System.arraycopy(v9fVar2.c, 0, copyOf2, v9fVar.a, v9fVar2.a);
            v9fVar = new v9f(i, copyOf, copyOf2, true);
        }
        txeVar.zzb = v9fVar;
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
        int m = rte.m(i) * size;
        if (list instanceof k1f) {
            k1f k1fVar = (k1f) list;
            while (i2 < size) {
                Object d2 = k1fVar.d(i2);
                if (d2 instanceof xse) {
                    int i3 = ((xse) d2).i();
                    m = qte.a(i3, i3, m);
                } else {
                    m = rte.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof xse) {
                int i4 = ((xse) obj).i();
                m = qte.a(i4, i4, m);
            } else {
                m = rte.f((String) obj) + m;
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
        if (list instanceof x1f) {
            x1f x1fVar = (x1f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rte.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, ved vedVar) {
        if (list != null && !list.isEmpty()) {
            vedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                rte rteVar = (rte) vedVar.b;
                xse xseVar = (xse) list.get(i2);
                rteVar.c(i, 2);
                rteVar.g(xseVar.i());
                rteVar.k(xseVar.b, xseVar.m(), xseVar.i());
            }
        }
    }

    public static void m(int i, List list, ved vedVar, c7f c7fVar) {
        if (list != null && !list.isEmpty()) {
            vedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                vedVar.d(i, list.get(i2), c7fVar);
            }
        }
    }

    public static void n(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            int i2 = 0;
            if (z) {
                rteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                rteVar.g(i3);
                while (i2 < list.size()) {
                    rteVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                rteVar.c(i, 5);
                rteVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = rte.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((xse) list.get(i2)).i();
            m = qte.a(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof x1f) {
                et2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += rte.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rte.o(((Long) list.get(i3)).longValue());
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    rteVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                rteVar.c(i, 0);
                rteVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cye) {
            cye cyeVar = (cye) list;
            int i2 = 0;
            while (i < size) {
                cyeVar.j(i);
                i2 += rte.p(cyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += rte.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += rte.o(((Long) list.get(i3)).longValue());
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    rteVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                rteVar.c(i, 0);
                rteVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cye) {
            cye cyeVar = (cye) list;
            int i2 = 0;
            while (i < size) {
                cyeVar.j(i);
                i2 += rte.p(cyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += rte.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            if (z) {
                rteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += rte.o((longValue << 1) ^ (longValue >> 63));
                }
                rteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    rteVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                rteVar.c(i, 0);
                rteVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cye) {
            cye cyeVar = (cye) list;
            int i2 = 0;
            while (i < size) {
                cyeVar.j(i);
                i2 += rte.t(cyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += rte.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            int i2 = 0;
            if (z) {
                rteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                rteVar.g(i3);
                while (i2 < list.size()) {
                    rteVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                rteVar.c(i, 1);
                rteVar.j(longValue);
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
        if (list instanceof cye) {
            cye cyeVar = (cye) list;
            int i2 = 0;
            while (i < size) {
                cyeVar.j(i);
                int i3 = cyeVar.b[i];
                i2 += rte.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += rte.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, ved vedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rte rteVar = (rte) vedVar.b;
            int i2 = 0;
            if (z) {
                rteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                rteVar.g(i3);
                while (i2 < list.size()) {
                    rteVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                rteVar.c(i, 1);
                rteVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return rte.v(i) * size;
    }
}
