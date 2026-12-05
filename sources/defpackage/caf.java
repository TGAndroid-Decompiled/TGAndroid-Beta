package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class caf {
    public static final Class a;
    public static final jcf b;
    public static final jcf c;
    public static final jcf d;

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

    public static void B(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += jwe.p(((Integer) list.get(i3)).intValue());
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    jweVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                jweVar.c(i, 0);
                jweVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return jwe.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += jwe.t(((Integer) list.get(i3)).intValue());
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    jweVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                jweVar.c(i, 0);
                jweVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += jwe.t((intValue << 1) ^ (intValue >> 31));
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    jweVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                jweVar.c(i, 0);
                jweVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            int i2 = 0;
            if (z) {
                jweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                jweVar.g(i3);
                while (i2 < list.size()) {
                    jweVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                jweVar.c(i, 5);
                jweVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            int i2 = 0;
            if (z) {
                jweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                jweVar.g(i3);
                while (i2 < list.size()) {
                    jweVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                jweVar.c(i, 5);
                jweVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += jwe.p(((Integer) list.get(i3)).intValue());
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    jweVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                jweVar.c(i, 0);
                jweVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    jweVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                jweVar.c(i, 0);
                jweVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, u9f u9fVar) {
        nqe nqeVar = (nqe) obj;
        int t = jwe.t(i << 3);
        int c2 = nqeVar.c();
        if (c2 == -1) {
            c2 = u9fVar.zzb(nqeVar);
            nqeVar.b(c2);
        }
        return iwe.a(c2, c2, t);
    }

    public static int b(int i, List list, u9f u9fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = jwe.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            nqe nqeVar = (nqe) list.get(i2);
            int c2 = nqeVar.c();
            if (c2 == -1) {
                c2 = u9fVar.zzb(nqeVar);
                nqeVar.b(c2);
            }
            m = iwe.a(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof p4f) {
            p4f p4fVar = (p4f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jwe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static jcf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (jcf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, hpe hpeVar) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            byte[] bArr = jweVar.b;
            if (list instanceof c4f) {
                c4f c4fVar = (c4f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = c4fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        jweVar.c(i, 2);
                        int i3 = jweVar.d;
                        try {
                            int t = jwe.t(str.length() * 3);
                            int t2 = jwe.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                jweVar.d = i4;
                                int b2 = odf.a.b(str, bArr, i4, jweVar.e());
                                jweVar.d = i3;
                                jweVar.g((b2 - i3) - t2);
                                jweVar.d = b2;
                            } else {
                                jweVar.g(odf.a(str));
                                jweVar.d = odf.a.b(str, bArr, jweVar.d, jweVar.e());
                            }
                        } catch (IndexOutOfBoundsException e) {
                            throw new kwe(e);
                        } catch (wdf e2) {
                            jweVar.d = i3;
                            jwe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(e1f.a);
                            try {
                                jweVar.g(bytes.length);
                                jweVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e3) {
                                throw new kwe(e3);
                            } catch (kwe e4) {
                                throw e4;
                            }
                        }
                    } else {
                        pve pveVar = (pve) d2;
                        jweVar.c(i, 2);
                        jweVar.g(pveVar.i());
                        jweVar.k(pveVar.b, pveVar.m(), pveVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                jweVar.c(i, 2);
                int i6 = jweVar.d;
                try {
                    int t3 = jwe.t(str2.length() * 3);
                    int t4 = jwe.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        jweVar.d = i7;
                        int b3 = odf.a.b(str2, bArr, i7, jweVar.e());
                        jweVar.d = i6;
                        jweVar.g((b3 - i6) - t4);
                        jweVar.d = b3;
                    } else {
                        jweVar.g(odf.a(str2));
                        jweVar.d = odf.a.b(str2, bArr, jweVar.d, jweVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new kwe(e5);
                } catch (wdf e6) {
                    jweVar.d = i6;
                    jwe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(e1f.a);
                    try {
                        jweVar.g(bytes2.length);
                        jweVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new kwe(e7);
                    } catch (kwe e8) {
                        throw e8;
                    }
                }
            }
        }
    }

    public static void f(int i, List list, hpe hpeVar, u9f u9fVar) {
        if (list != null && !list.isEmpty()) {
            hpeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                hpeVar.d(i, list.get(i2), u9fVar);
            }
        }
    }

    public static void g(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            int i2 = 0;
            if (z) {
                jweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                jweVar.g(i3);
                while (i2 < list.size()) {
                    jweVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                jweVar.c(i, 1);
                jweVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(jcf jcfVar, l0f l0fVar, l0f l0fVar2) {
        jcfVar.getClass();
        ncf ncfVar = l0fVar.zzb;
        ncf ncfVar2 = l0fVar2.zzb;
        if (!ncfVar2.equals(ncf.f)) {
            int i = ncfVar.a + ncfVar2.a;
            int[] copyOf = Arrays.copyOf(ncfVar.b, i);
            System.arraycopy(ncfVar2.b, 0, copyOf, ncfVar.a, ncfVar2.a);
            Object[] copyOf2 = Arrays.copyOf(ncfVar.c, i);
            System.arraycopy(ncfVar2.c, 0, copyOf2, ncfVar.a, ncfVar2.a);
            ncfVar = new ncf(i, copyOf, copyOf2, true);
        }
        l0fVar.zzb = ncfVar;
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
        int m = jwe.m(i) * size;
        if (list instanceof c4f) {
            c4f c4fVar = (c4f) list;
            while (i2 < size) {
                Object d2 = c4fVar.d(i2);
                if (d2 instanceof pve) {
                    int i3 = ((pve) d2).i();
                    m = iwe.a(i3, i3, m);
                } else {
                    m = jwe.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof pve) {
                int i4 = ((pve) obj).i();
                m = iwe.a(i4, i4, m);
            } else {
                m = jwe.f((String) obj) + m;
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
        if (list instanceof p4f) {
            p4f p4fVar = (p4f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jwe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, hpe hpeVar) {
        if (list != null && !list.isEmpty()) {
            hpeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                jwe jweVar = (jwe) hpeVar.a;
                pve pveVar = (pve) list.get(i2);
                jweVar.c(i, 2);
                jweVar.g(pveVar.i());
                jweVar.k(pveVar.b, pveVar.m(), pveVar.i());
            }
        }
    }

    public static void m(int i, List list, hpe hpeVar, u9f u9fVar) {
        if (list != null && !list.isEmpty()) {
            hpeVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                hpeVar.g(i, list.get(i2), u9fVar);
            }
        }
    }

    public static void n(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            int i2 = 0;
            if (z) {
                jweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                jweVar.g(i3);
                while (i2 < list.size()) {
                    jweVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                jweVar.c(i, 5);
                jweVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = jwe.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((pve) list.get(i2)).i();
            m = iwe.a(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof p4f) {
                zt2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += jwe.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += jwe.o(((Long) list.get(i3)).longValue());
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    jweVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                jweVar.c(i, 0);
                jweVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof u0f) {
            u0f u0fVar = (u0f) list;
            int i2 = 0;
            while (i < size) {
                u0fVar.j(i);
                i2 += jwe.p(u0fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jwe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += jwe.o(((Long) list.get(i3)).longValue());
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    jweVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                jweVar.c(i, 0);
                jweVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof u0f) {
            u0f u0fVar = (u0f) list;
            int i2 = 0;
            while (i < size) {
                u0fVar.j(i);
                i2 += jwe.p(u0fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jwe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            if (z) {
                jweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += jwe.o((longValue << 1) ^ (longValue >> 63));
                }
                jweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    jweVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                jweVar.c(i, 0);
                jweVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof u0f) {
            u0f u0fVar = (u0f) list;
            int i2 = 0;
            while (i < size) {
                u0fVar.j(i);
                i2 += jwe.t(u0fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jwe.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            int i2 = 0;
            if (z) {
                jweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                jweVar.g(i3);
                while (i2 < list.size()) {
                    jweVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                jweVar.c(i, 1);
                jweVar.j(longValue);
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
        if (list instanceof u0f) {
            u0f u0fVar = (u0f) list;
            int i2 = 0;
            while (i < size) {
                u0fVar.j(i);
                int i3 = u0fVar.b[i];
                i2 += jwe.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += jwe.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, hpe hpeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jwe jweVar = (jwe) hpeVar.a;
            int i2 = 0;
            if (z) {
                jweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                jweVar.g(i3);
                while (i2 < list.size()) {
                    jweVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                jweVar.c(i, 1);
                jweVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return jwe.v(i) * size;
    }
}
