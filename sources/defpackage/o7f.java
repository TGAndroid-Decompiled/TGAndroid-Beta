package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class o7f {
    public static final Class a;
    public static final v9f b;
    public static final v9f c;
    public static final v9f d;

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

    public static void B(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += vte.p(((Integer) list.get(i3)).intValue());
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    vteVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                vteVar.c(i, 0);
                vteVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return vte.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += vte.t(((Integer) list.get(i3)).intValue());
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    vteVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                vteVar.c(i, 0);
                vteVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += vte.t((intValue << 1) ^ (intValue >> 31));
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    vteVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                vteVar.c(i, 0);
                vteVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            int i2 = 0;
            if (z) {
                vteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                vteVar.g(i3);
                while (i2 < list.size()) {
                    vteVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                vteVar.c(i, 5);
                vteVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            int i2 = 0;
            if (z) {
                vteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                vteVar.g(i3);
                while (i2 < list.size()) {
                    vteVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                vteVar.c(i, 5);
                vteVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += vte.p(((Integer) list.get(i3)).intValue());
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    vteVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                vteVar.c(i, 0);
                vteVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    vteVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                vteVar.c(i, 0);
                vteVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, g7f g7fVar) {
        zne zneVar = (zne) obj;
        int t = vte.t(i << 3);
        int c2 = zneVar.c();
        if (c2 == -1) {
            c2 = g7fVar.zzb(zneVar);
            zneVar.b(c2);
        }
        return ute.a(c2, c2, t);
    }

    public static int b(int i, List list, g7f g7fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = vte.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            zne zneVar = (zne) list.get(i2);
            int c2 = zneVar.c();
            if (c2 == -1) {
                c2 = g7fVar.zzb(zneVar);
                zneVar.b(c2);
            }
            m = ute.a(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof b2f) {
            b2f b2fVar = (b2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += vte.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static v9f d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (v9f) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, zed zedVar) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            byte[] bArr = vteVar.b;
            if (list instanceof o1f) {
                o1f o1fVar = (o1f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = o1fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        vteVar.c(i, 2);
                        int i3 = vteVar.d;
                        try {
                            int t = vte.t(str.length() * 3);
                            int t2 = vte.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                vteVar.d = i4;
                                int b2 = zaf.a.b(str, bArr, i4, vteVar.e());
                                vteVar.d = i3;
                                vteVar.g((b2 - i3) - t2);
                                vteVar.d = b2;
                            } else {
                                vteVar.g(zaf.a(str));
                                vteVar.d = zaf.a.b(str, bArr, vteVar.d, vteVar.e());
                            }
                        } catch (ibf e) {
                            vteVar.d = i3;
                            vte.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(qye.a);
                            try {
                                vteVar.g(bytes.length);
                                vteVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new wte(e2);
                            } catch (wte e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new wte(e4);
                        }
                    } else {
                        bte bteVar = (bte) d2;
                        vteVar.c(i, 2);
                        vteVar.g(bteVar.i());
                        vteVar.k(bteVar.b, bteVar.m(), bteVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                vteVar.c(i, 2);
                int i6 = vteVar.d;
                try {
                    int t3 = vte.t(str2.length() * 3);
                    int t4 = vte.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        vteVar.d = i7;
                        int b3 = zaf.a.b(str2, bArr, i7, vteVar.e());
                        vteVar.d = i6;
                        vteVar.g((b3 - i6) - t4);
                        vteVar.d = b3;
                    } else {
                        vteVar.g(zaf.a(str2));
                        vteVar.d = zaf.a.b(str2, bArr, vteVar.d, vteVar.e());
                    }
                } catch (ibf e5) {
                    vteVar.d = i6;
                    vte.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(qye.a);
                    try {
                        vteVar.g(bytes2.length);
                        vteVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new wte(e6);
                    } catch (wte e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new wte(e8);
                }
            }
        }
    }

    public static void f(int i, List list, zed zedVar, g7f g7fVar) {
        if (list != null && !list.isEmpty()) {
            zedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                zedVar.b(i, list.get(i2), g7fVar);
            }
        }
    }

    public static void g(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            int i2 = 0;
            if (z) {
                vteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                vteVar.g(i3);
                while (i2 < list.size()) {
                    vteVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                vteVar.c(i, 1);
                vteVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(v9f v9fVar, xxe xxeVar, xxe xxeVar2) {
        v9fVar.getClass();
        z9f z9fVar = xxeVar.zzb;
        z9f z9fVar2 = xxeVar2.zzb;
        if (!z9fVar2.equals(z9f.f)) {
            int i = z9fVar.a + z9fVar2.a;
            int[] copyOf = Arrays.copyOf(z9fVar.b, i);
            System.arraycopy(z9fVar2.b, 0, copyOf, z9fVar.a, z9fVar2.a);
            Object[] copyOf2 = Arrays.copyOf(z9fVar.c, i);
            System.arraycopy(z9fVar2.c, 0, copyOf2, z9fVar.a, z9fVar2.a);
            z9fVar = new z9f(i, copyOf, copyOf2, true);
        }
        xxeVar.zzb = z9fVar;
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
        int m = vte.m(i) * size;
        if (list instanceof o1f) {
            o1f o1fVar = (o1f) list;
            while (i2 < size) {
                Object d2 = o1fVar.d(i2);
                if (d2 instanceof bte) {
                    int i3 = ((bte) d2).i();
                    m = ute.a(i3, i3, m);
                } else {
                    m = vte.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof bte) {
                int i4 = ((bte) obj).i();
                m = ute.a(i4, i4, m);
            } else {
                m = vte.f((String) obj) + m;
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
        if (list instanceof b2f) {
            b2f b2fVar = (b2f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += vte.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, zed zedVar) {
        if (list != null && !list.isEmpty()) {
            zedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                vte vteVar = (vte) zedVar.b;
                bte bteVar = (bte) list.get(i2);
                vteVar.c(i, 2);
                vteVar.g(bteVar.i());
                vteVar.k(bteVar.b, bteVar.m(), bteVar.i());
            }
        }
    }

    public static void m(int i, List list, zed zedVar, g7f g7fVar) {
        if (list != null && !list.isEmpty()) {
            zedVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                zedVar.d(i, list.get(i2), g7fVar);
            }
        }
    }

    public static void n(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            int i2 = 0;
            if (z) {
                vteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                vteVar.g(i3);
                while (i2 < list.size()) {
                    vteVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                vteVar.c(i, 5);
                vteVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = vte.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((bte) list.get(i2)).i();
            m = ute.a(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof b2f) {
                et2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += vte.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += vte.o(((Long) list.get(i3)).longValue());
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    vteVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                vteVar.c(i, 0);
                vteVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof gye) {
            gye gyeVar = (gye) list;
            int i2 = 0;
            while (i < size) {
                gyeVar.j(i);
                i2 += vte.p(gyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += vte.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += vte.o(((Long) list.get(i3)).longValue());
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    vteVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                vteVar.c(i, 0);
                vteVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof gye) {
            gye gyeVar = (gye) list;
            int i2 = 0;
            while (i < size) {
                gyeVar.j(i);
                i2 += vte.p(gyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += vte.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            if (z) {
                vteVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += vte.o((longValue << 1) ^ (longValue >> 63));
                }
                vteVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    vteVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                vteVar.c(i, 0);
                vteVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof gye) {
            gye gyeVar = (gye) list;
            int i2 = 0;
            while (i < size) {
                gyeVar.j(i);
                i2 += vte.t(gyeVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += vte.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            int i2 = 0;
            if (z) {
                vteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                vteVar.g(i3);
                while (i2 < list.size()) {
                    vteVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                vteVar.c(i, 1);
                vteVar.j(longValue);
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
        if (list instanceof gye) {
            gye gyeVar = (gye) list;
            int i2 = 0;
            while (i < size) {
                gyeVar.j(i);
                int i3 = gyeVar.b[i];
                i2 += vte.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += vte.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, zed zedVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            vte vteVar = (vte) zedVar.b;
            int i2 = 0;
            if (z) {
                vteVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                vteVar.g(i3);
                while (i2 < list.size()) {
                    vteVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                vteVar.c(i, 1);
                vteVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return vte.v(i) * size;
    }
}
