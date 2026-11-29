package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class f5f {
    public static final Class a;
    public static final m7f b;
    public static final m7f c;
    public static final m7f d;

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

    public static void B(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += lre.p(((Integer) list.get(i3)).intValue());
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    lreVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                lreVar.c(i, 0);
                lreVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return lre.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += lre.t(((Integer) list.get(i3)).intValue());
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    lreVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                lreVar.c(i, 0);
                lreVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += lre.t((intValue << 1) ^ (intValue >> 31));
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    lreVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                lreVar.c(i, 0);
                lreVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            int i2 = 0;
            if (z) {
                lreVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                lreVar.g(i3);
                while (i2 < list.size()) {
                    lreVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                lreVar.c(i, 5);
                lreVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            int i2 = 0;
            if (z) {
                lreVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                lreVar.g(i3);
                while (i2 < list.size()) {
                    lreVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                lreVar.c(i, 5);
                lreVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += lre.p(((Integer) list.get(i3)).intValue());
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    lreVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                lreVar.c(i, 0);
                lreVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    lreVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                lreVar.c(i, 0);
                lreVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, x4f x4fVar) {
        qle qleVar = (qle) obj;
        int t = lre.t(i << 3);
        int c2 = qleVar.c();
        if (c2 == -1) {
            c2 = x4fVar.zzb(qleVar);
            qleVar.b(c2);
        }
        return yqb.A(c2, c2, t);
    }

    public static int b(int i, List list, x4f x4fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = lre.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            qle qleVar = (qle) list.get(i2);
            int c2 = qleVar.c();
            if (c2 == -1) {
                c2 = x4fVar.zzb(qleVar);
                qleVar.b(c2);
            }
            m = yqb.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof rze) {
            rze rzeVar = (rze) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += lre.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static m7f d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (m7f) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, ptd ptdVar) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            byte[] bArr = lreVar.b;
            if (list instanceof eze) {
                eze ezeVar = (eze) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = ezeVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        lreVar.c(i, 2);
                        int i3 = lreVar.d;
                        try {
                            int t = lre.t(str.length() * 3);
                            int t2 = lre.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                lreVar.d = i4;
                                int b2 = q8f.a.b(str, bArr, i4, lreVar.e());
                                lreVar.d = i3;
                                lreVar.g((b2 - i3) - t2);
                                lreVar.d = b2;
                            } else {
                                lreVar.g(q8f.a(str));
                                lreVar.d = q8f.a.b(str, bArr, lreVar.d, lreVar.e());
                            }
                        } catch (IndexOutOfBoundsException e) {
                            throw new mre(e);
                        } catch (z8f e2) {
                            lreVar.d = i3;
                            lre.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(gwe.a);
                            try {
                                lreVar.g(bytes.length);
                                lreVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e3) {
                                throw new mre(e3);
                            } catch (mre e4) {
                                throw e4;
                            }
                        }
                    } else {
                        sqe sqeVar = (sqe) d2;
                        lreVar.c(i, 2);
                        lreVar.g(sqeVar.i());
                        lreVar.k(sqeVar.b, sqeVar.m(), sqeVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                lreVar.c(i, 2);
                int i6 = lreVar.d;
                try {
                    int t3 = lre.t(str2.length() * 3);
                    int t4 = lre.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        lreVar.d = i7;
                        int b3 = q8f.a.b(str2, bArr, i7, lreVar.e());
                        lreVar.d = i6;
                        lreVar.g((b3 - i6) - t4);
                        lreVar.d = b3;
                    } else {
                        lreVar.g(q8f.a(str2));
                        lreVar.d = q8f.a.b(str2, bArr, lreVar.d, lreVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new mre(e5);
                } catch (z8f e6) {
                    lreVar.d = i6;
                    lre.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(gwe.a);
                    try {
                        lreVar.g(bytes2.length);
                        lreVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new mre(e7);
                    } catch (mre e8) {
                        throw e8;
                    }
                }
            }
        }
    }

    public static void f(int i, List list, ptd ptdVar, x4f x4fVar) {
        if (list != null && !list.isEmpty()) {
            ptdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                ptdVar.g(i, list.get(i2), x4fVar);
            }
        }
    }

    public static void g(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            int i2 = 0;
            if (z) {
                lreVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                lreVar.g(i3);
                while (i2 < list.size()) {
                    lreVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                lreVar.c(i, 1);
                lreVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(m7f m7fVar, nve nveVar, nve nveVar2) {
        m7fVar.getClass();
        q7f q7fVar = nveVar.zzb;
        q7f q7fVar2 = nveVar2.zzb;
        if (!q7fVar2.equals(q7f.f)) {
            int i = q7fVar.a + q7fVar2.a;
            int[] copyOf = Arrays.copyOf(q7fVar.b, i);
            System.arraycopy(q7fVar2.b, 0, copyOf, q7fVar.a, q7fVar2.a);
            Object[] copyOf2 = Arrays.copyOf(q7fVar.c, i);
            System.arraycopy(q7fVar2.c, 0, copyOf2, q7fVar.a, q7fVar2.a);
            q7fVar = new q7f(i, copyOf, copyOf2, true);
        }
        nveVar.zzb = q7fVar;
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
        int m = lre.m(i) * size;
        if (list instanceof eze) {
            eze ezeVar = (eze) list;
            while (i2 < size) {
                Object d2 = ezeVar.d(i2);
                if (d2 instanceof sqe) {
                    int i3 = ((sqe) d2).i();
                    m = yqb.A(i3, i3, m);
                } else {
                    m = lre.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof sqe) {
                int i4 = ((sqe) obj).i();
                m = yqb.A(i4, i4, m);
            } else {
                m = lre.f((String) obj) + m;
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
        if (list instanceof rze) {
            rze rzeVar = (rze) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += lre.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, ptd ptdVar) {
        if (list != null && !list.isEmpty()) {
            ptdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                lre lreVar = (lre) ptdVar.b;
                sqe sqeVar = (sqe) list.get(i2);
                lreVar.c(i, 2);
                lreVar.g(sqeVar.i());
                lreVar.k(sqeVar.b, sqeVar.m(), sqeVar.i());
            }
        }
    }

    public static void m(int i, List list, ptd ptdVar, x4f x4fVar) {
        if (list != null && !list.isEmpty()) {
            ptdVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                ptdVar.i(i, list.get(i2), x4fVar);
            }
        }
    }

    public static void n(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            int i2 = 0;
            if (z) {
                lreVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                lreVar.g(i3);
                while (i2 < list.size()) {
                    lreVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                lreVar.c(i, 5);
                lreVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = lre.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((sqe) list.get(i2)).i();
            m = yqb.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof rze) {
                ht2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += lre.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += lre.o(((Long) list.get(i3)).longValue());
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    lreVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                lreVar.c(i, 0);
                lreVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof wve) {
            wve wveVar = (wve) list;
            int i2 = 0;
            while (i < size) {
                wveVar.j(i);
                i2 += lre.p(wveVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lre.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += lre.o(((Long) list.get(i3)).longValue());
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    lreVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                lreVar.c(i, 0);
                lreVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof wve) {
            wve wveVar = (wve) list;
            int i2 = 0;
            while (i < size) {
                wveVar.j(i);
                i2 += lre.p(wveVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lre.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            if (z) {
                lreVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += lre.o((longValue << 1) ^ (longValue >> 63));
                }
                lreVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    lreVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                lreVar.c(i, 0);
                lreVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof wve) {
            wve wveVar = (wve) list;
            int i2 = 0;
            while (i < size) {
                wveVar.j(i);
                i2 += lre.t(wveVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lre.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            int i2 = 0;
            if (z) {
                lreVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                lreVar.g(i3);
                while (i2 < list.size()) {
                    lreVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                lreVar.c(i, 1);
                lreVar.j(longValue);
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
        if (list instanceof wve) {
            wve wveVar = (wve) list;
            int i2 = 0;
            while (i < size) {
                wveVar.j(i);
                int i3 = wveVar.b[i];
                i2 += lre.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += lre.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, ptd ptdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lre lreVar = (lre) ptdVar.b;
            int i2 = 0;
            if (z) {
                lreVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                lreVar.g(i3);
                while (i2 < list.size()) {
                    lreVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                lreVar.c(i, 1);
                lreVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return lre.v(i) * size;
    }
}
