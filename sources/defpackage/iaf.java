package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class iaf {
    public static final Class a;
    public static final pcf b;
    public static final pcf c;
    public static final pcf d;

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

    public static void B(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += nwe.p(((Integer) list.get(i3)).intValue());
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    nweVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                nweVar.c(i, 0);
                nweVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return nwe.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += nwe.t(((Integer) list.get(i3)).intValue());
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    nweVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                nweVar.c(i, 0);
                nweVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += nwe.t((intValue << 1) ^ (intValue >> 31));
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    nweVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                nweVar.c(i, 0);
                nweVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            int i2 = 0;
            if (z) {
                nweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                nweVar.g(i3);
                while (i2 < list.size()) {
                    nweVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nweVar.c(i, 5);
                nweVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            int i2 = 0;
            if (z) {
                nweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                nweVar.g(i3);
                while (i2 < list.size()) {
                    nweVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nweVar.c(i, 5);
                nweVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += nwe.p(((Integer) list.get(i3)).intValue());
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    nweVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                nweVar.c(i, 0);
                nweVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    nweVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                nweVar.c(i, 0);
                nweVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, z9f z9fVar) {
        sqe sqeVar = (sqe) obj;
        int t = nwe.t(i << 3);
        int c2 = sqeVar.c();
        if (c2 == -1) {
            c2 = z9fVar.zzb(sqeVar);
            sqeVar.b(c2);
        }
        return pvb.A(c2, c2, t);
    }

    public static int b(int i, List list, z9f z9fVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = nwe.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            sqe sqeVar = (sqe) list.get(i2);
            int c2 = sqeVar.c();
            if (c2 == -1) {
                c2 = z9fVar.zzb(sqeVar);
                sqeVar.b(c2);
            }
            m = pvb.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t4f) {
            t4f t4fVar = (t4f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += nwe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static pcf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (pcf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, sg9 sg9Var) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            byte[] bArr = nweVar.b;
            if (list instanceof g4f) {
                g4f g4fVar = (g4f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = g4fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        nweVar.c(i, 2);
                        int i3 = nweVar.d;
                        try {
                            int t = nwe.t(str.length() * 3);
                            int t2 = nwe.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                nweVar.d = i4;
                                int b2 = udf.a.b(str, bArr, i4, nweVar.e());
                                nweVar.d = i3;
                                nweVar.g((b2 - i3) - t2);
                                nweVar.d = b2;
                            } else {
                                nweVar.g(udf.a(str));
                                nweVar.d = udf.a.b(str, bArr, nweVar.d, nweVar.e());
                            }
                        } catch (cef e) {
                            nweVar.d = i3;
                            nwe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                            byte[] bytes = str.getBytes(i1f.a);
                            try {
                                nweVar.g(bytes.length);
                                nweVar.k(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e2) {
                                throw new owe(e2);
                            } catch (owe e3) {
                                throw e3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            throw new owe(e4);
                        }
                    } else {
                        uve uveVar = (uve) d2;
                        nweVar.c(i, 2);
                        nweVar.g(uveVar.i());
                        nweVar.k(uveVar.b, uveVar.m(), uveVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                nweVar.c(i, 2);
                int i6 = nweVar.d;
                try {
                    int t3 = nwe.t(str2.length() * 3);
                    int t4 = nwe.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        nweVar.d = i7;
                        int b3 = udf.a.b(str2, bArr, i7, nweVar.e());
                        nweVar.d = i6;
                        nweVar.g((b3 - i6) - t4);
                        nweVar.d = b3;
                    } else {
                        nweVar.g(udf.a(str2));
                        nweVar.d = udf.a.b(str2, bArr, nweVar.d, nweVar.e());
                    }
                } catch (cef e5) {
                    nweVar.d = i6;
                    nwe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(i1f.a);
                    try {
                        nweVar.g(bytes2.length);
                        nweVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new owe(e6);
                    } catch (owe e7) {
                        throw e7;
                    }
                } catch (IndexOutOfBoundsException e8) {
                    throw new owe(e8);
                }
            }
        }
    }

    public static void f(int i, List list, sg9 sg9Var, z9f z9fVar) {
        if (list != null && !list.isEmpty()) {
            sg9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                sg9Var.p(i, list.get(i2), z9fVar);
            }
        }
    }

    public static void g(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            int i2 = 0;
            if (z) {
                nweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                nweVar.g(i3);
                while (i2 < list.size()) {
                    nweVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                nweVar.c(i, 1);
                nweVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(pcf pcfVar, p0f p0fVar, p0f p0fVar2) {
        pcfVar.getClass();
        tcf tcfVar = p0fVar.zzb;
        tcf tcfVar2 = p0fVar2.zzb;
        if (!tcfVar2.equals(tcf.f)) {
            int i = tcfVar.a + tcfVar2.a;
            int[] copyOf = Arrays.copyOf(tcfVar.b, i);
            System.arraycopy(tcfVar2.b, 0, copyOf, tcfVar.a, tcfVar2.a);
            Object[] copyOf2 = Arrays.copyOf(tcfVar.c, i);
            System.arraycopy(tcfVar2.c, 0, copyOf2, tcfVar.a, tcfVar2.a);
            tcfVar = new tcf(i, copyOf, copyOf2, true);
        }
        p0fVar.zzb = tcfVar;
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
        int m = nwe.m(i) * size;
        if (list instanceof g4f) {
            g4f g4fVar = (g4f) list;
            while (i2 < size) {
                Object d2 = g4fVar.d(i2);
                if (d2 instanceof uve) {
                    int i3 = ((uve) d2).i();
                    m = pvb.A(i3, i3, m);
                } else {
                    m = nwe.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof uve) {
                int i4 = ((uve) obj).i();
                m = pvb.A(i4, i4, m);
            } else {
                m = nwe.f((String) obj) + m;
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
        if (list instanceof t4f) {
            t4f t4fVar = (t4f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += nwe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, sg9 sg9Var) {
        if (list != null && !list.isEmpty()) {
            sg9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                nwe nweVar = (nwe) sg9Var.b;
                uve uveVar = (uve) list.get(i2);
                nweVar.c(i, 2);
                nweVar.g(uveVar.i());
                nweVar.k(uveVar.b, uveVar.m(), uveVar.i());
            }
        }
    }

    public static void m(int i, List list, sg9 sg9Var, z9f z9fVar) {
        if (list != null && !list.isEmpty()) {
            sg9Var.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                sg9Var.r(i, list.get(i2), z9fVar);
            }
        }
    }

    public static void n(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            int i2 = 0;
            if (z) {
                nweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                nweVar.g(i3);
                while (i2 < list.size()) {
                    nweVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                nweVar.c(i, 5);
                nweVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = nwe.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((uve) list.get(i2)).i();
            m = pvb.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof t4f) {
                gu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += nwe.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += nwe.o(((Long) list.get(i3)).longValue());
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    nweVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                nweVar.c(i, 0);
                nweVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0f) {
            y0f y0fVar = (y0f) list;
            int i2 = 0;
            while (i < size) {
                y0fVar.j(i);
                i2 += nwe.p(y0fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += nwe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += nwe.o(((Long) list.get(i3)).longValue());
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    nweVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                nweVar.c(i, 0);
                nweVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0f) {
            y0f y0fVar = (y0f) list;
            int i2 = 0;
            while (i < size) {
                y0fVar.j(i);
                i2 += nwe.p(y0fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += nwe.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            if (z) {
                nweVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += nwe.o((longValue << 1) ^ (longValue >> 63));
                }
                nweVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    nweVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                nweVar.c(i, 0);
                nweVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0f) {
            y0f y0fVar = (y0f) list;
            int i2 = 0;
            while (i < size) {
                y0fVar.j(i);
                i2 += nwe.t(y0fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += nwe.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            int i2 = 0;
            if (z) {
                nweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                nweVar.g(i3);
                while (i2 < list.size()) {
                    nweVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                nweVar.c(i, 1);
                nweVar.j(longValue);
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
        if (list instanceof y0f) {
            y0f y0fVar = (y0f) list;
            int i2 = 0;
            while (i < size) {
                y0fVar.j(i);
                int i3 = y0fVar.b[i];
                i2 += nwe.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += nwe.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, sg9 sg9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            nwe nweVar = (nwe) sg9Var.b;
            int i2 = 0;
            if (z) {
                nweVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                nweVar.g(i3);
                while (i2 < list.size()) {
                    nweVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                nweVar.c(i, 1);
                nweVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return nwe.v(i) * size;
    }
}
