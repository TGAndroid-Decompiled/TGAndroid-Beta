package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class vcf {
    public static final Class a;
    public static final cff b;
    public static final cff c;
    public static final cff d;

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

    public static void B(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += bze.p(((Integer) list.get(i3)).intValue());
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    bzeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                bzeVar.c(i, 0);
                bzeVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return bze.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += bze.t(((Integer) list.get(i3)).intValue());
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    bzeVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                bzeVar.c(i, 0);
                bzeVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += bze.t((intValue << 1) ^ (intValue >> 31));
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    bzeVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                bzeVar.c(i, 0);
                bzeVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            int i2 = 0;
            if (z) {
                bzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                bzeVar.g(i3);
                while (i2 < list.size()) {
                    bzeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                bzeVar.c(i, 5);
                bzeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            int i2 = 0;
            if (z) {
                bzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                bzeVar.g(i3);
                while (i2 < list.size()) {
                    bzeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                bzeVar.c(i, 5);
                bzeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += bze.p(((Integer) list.get(i3)).intValue());
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    bzeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                bzeVar.c(i, 0);
                bzeVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    bzeVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                bzeVar.c(i, 0);
                bzeVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, ncf ncfVar) {
        gte gteVar = (gte) obj;
        int t = bze.t(i << 3);
        int c2 = gteVar.c();
        if (c2 == -1) {
            c2 = ncfVar.zzb(gteVar);
            gteVar.b(c2);
        }
        return j4c.A(c2, c2, t);
    }

    public static int b(int i, List list, ncf ncfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = bze.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            gte gteVar = (gte) list.get(i2);
            int c2 = gteVar.c();
            if (c2 == -1) {
                c2 = ncfVar.zzb(gteVar);
                gteVar.b(c2);
            }
            m = j4c.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof h7f) {
            h7f h7fVar = (h7f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += bze.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static cff d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (cff) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, vid vidVar) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            byte[] bArr = bzeVar.b;
            if (list instanceof u6f) {
                u6f u6fVar = (u6f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = u6fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        bzeVar.c(i, 2);
                        int i3 = bzeVar.d;
                        try {
                            int t = bze.t(str.length() * 3);
                            int t2 = bze.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                bzeVar.d = i4;
                                int b2 = hgf.a.b(str, bArr, i4, bzeVar.e());
                                bzeVar.d = i3;
                                bzeVar.g((b2 - i3) - t2);
                                bzeVar.d = b2;
                            } else {
                                bzeVar.g(hgf.a(str));
                                bzeVar.d = hgf.a.b(str, bArr, bzeVar.d, bzeVar.e());
                            }
                        } catch (IndexOutOfBoundsException e) {
                            throw new cze(e);
                        } catch (pgf e2) {
                            bzeVar.d = i3;
                            bze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(w3f.a);
                            try {
                                bzeVar.g(bytes.length);
                                bzeVar.k(bytes, 0, bytes.length);
                            } catch (cze e3) {
                                throw e3;
                            } catch (IndexOutOfBoundsException e4) {
                                throw new cze(e4);
                            }
                        }
                    } else {
                        iye iyeVar = (iye) d2;
                        bzeVar.c(i, 2);
                        bzeVar.g(iyeVar.i());
                        bzeVar.k(iyeVar.b, iyeVar.m(), iyeVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                bzeVar.c(i, 2);
                int i6 = bzeVar.d;
                try {
                    int t3 = bze.t(str2.length() * 3);
                    int t4 = bze.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        bzeVar.d = i7;
                        int b3 = hgf.a.b(str2, bArr, i7, bzeVar.e());
                        bzeVar.d = i6;
                        bzeVar.g((b3 - i6) - t4);
                        bzeVar.d = b3;
                    } else {
                        bzeVar.g(hgf.a(str2));
                        bzeVar.d = hgf.a.b(str2, bArr, bzeVar.d, bzeVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new cze(e5);
                } catch (pgf e6) {
                    bzeVar.d = i6;
                    bze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(w3f.a);
                    try {
                        bzeVar.g(bytes2.length);
                        bzeVar.k(bytes2, 0, bytes2.length);
                    } catch (cze e7) {
                        throw e7;
                    } catch (IndexOutOfBoundsException e8) {
                        throw new cze(e8);
                    }
                }
            }
        }
    }

    public static void f(int i, List list, vid vidVar, ncf ncfVar) {
        if (list != null && !list.isEmpty()) {
            vidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                vidVar.h(i, list.get(i2), ncfVar);
            }
        }
    }

    public static void g(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            int i2 = 0;
            if (z) {
                bzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                bzeVar.g(i3);
                while (i2 < list.size()) {
                    bzeVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                bzeVar.c(i, 1);
                bzeVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(cff cffVar, d3f d3fVar, d3f d3fVar2) {
        cffVar.getClass();
        gff gffVar = d3fVar.zzb;
        gff gffVar2 = d3fVar2.zzb;
        if (!gffVar2.equals(gff.f)) {
            int i = gffVar.a + gffVar2.a;
            int[] copyOf = Arrays.copyOf(gffVar.b, i);
            System.arraycopy(gffVar2.b, 0, copyOf, gffVar.a, gffVar2.a);
            Object[] copyOf2 = Arrays.copyOf(gffVar.c, i);
            System.arraycopy(gffVar2.c, 0, copyOf2, gffVar.a, gffVar2.a);
            gffVar = new gff(i, copyOf, copyOf2, true);
        }
        d3fVar.zzb = gffVar;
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
        int m = bze.m(i) * size;
        if (list instanceof u6f) {
            u6f u6fVar = (u6f) list;
            while (i2 < size) {
                Object d2 = u6fVar.d(i2);
                if (d2 instanceof iye) {
                    int i3 = ((iye) d2).i();
                    m = j4c.A(i3, i3, m);
                } else {
                    m = bze.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof iye) {
                int i4 = ((iye) obj).i();
                m = j4c.A(i4, i4, m);
            } else {
                m = bze.f((String) obj) + m;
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
        if (list instanceof h7f) {
            h7f h7fVar = (h7f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += bze.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, vid vidVar) {
        if (list != null && !list.isEmpty()) {
            vidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                bze bzeVar = (bze) vidVar.b;
                iye iyeVar = (iye) list.get(i2);
                bzeVar.c(i, 2);
                bzeVar.g(iyeVar.i());
                bzeVar.k(iyeVar.b, iyeVar.m(), iyeVar.i());
            }
        }
    }

    public static void m(int i, List list, vid vidVar, ncf ncfVar) {
        if (list != null && !list.isEmpty()) {
            vidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                vidVar.k(i, list.get(i2), ncfVar);
            }
        }
    }

    public static void n(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            int i2 = 0;
            if (z) {
                bzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                bzeVar.g(i3);
                while (i2 < list.size()) {
                    bzeVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                bzeVar.c(i, 5);
                bzeVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = bze.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((iye) list.get(i2)).i();
            m = j4c.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof h7f) {
                zu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += bze.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += bze.o(((Long) list.get(i3)).longValue());
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    bzeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                bzeVar.c(i, 0);
                bzeVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof m3f) {
            m3f m3fVar = (m3f) list;
            int i2 = 0;
            while (i < size) {
                m3fVar.j(i);
                i2 += bze.p(m3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bze.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += bze.o(((Long) list.get(i3)).longValue());
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    bzeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                bzeVar.c(i, 0);
                bzeVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof m3f) {
            m3f m3fVar = (m3f) list;
            int i2 = 0;
            while (i < size) {
                m3fVar.j(i);
                i2 += bze.p(m3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bze.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            if (z) {
                bzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += bze.o((longValue << 1) ^ (longValue >> 63));
                }
                bzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    bzeVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                bzeVar.c(i, 0);
                bzeVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof m3f) {
            m3f m3fVar = (m3f) list;
            int i2 = 0;
            while (i < size) {
                m3fVar.j(i);
                i2 += bze.t(m3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bze.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            int i2 = 0;
            if (z) {
                bzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                bzeVar.g(i3);
                while (i2 < list.size()) {
                    bzeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                bzeVar.c(i, 1);
                bzeVar.j(longValue);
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
        if (list instanceof m3f) {
            m3f m3fVar = (m3f) list;
            int i2 = 0;
            while (i < size) {
                m3fVar.j(i);
                int i3 = m3fVar.b[i];
                i2 += bze.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += bze.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, vid vidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bze bzeVar = (bze) vidVar.b;
            int i2 = 0;
            if (z) {
                bzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                bzeVar.g(i3);
                while (i2 < list.size()) {
                    bzeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                bzeVar.c(i, 1);
                bzeVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return bze.v(i) * size;
    }
}
