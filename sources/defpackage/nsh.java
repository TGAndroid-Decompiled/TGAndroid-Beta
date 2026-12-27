package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class nsh {
    public static final Class a;
    public static final wsh b;
    public static final wsh c;

    static {
        Class<?> cls;
        Class<?> cls2;
        wsh wshVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                wshVar = (wsh) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = wshVar;
        c = new Object();
    }

    public static void a(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += zph.o((intValue << 1) ^ (intValue >> 31));
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    zphVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                zphVar.j(i << 3);
                zphVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += zph.p((longValue << 1) ^ (longValue >> 63));
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    zphVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                zphVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zph.o(((Integer) list.get(i4)).intValue());
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                zphVar.j(i << 3);
                zphVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zph.p(((Long) list.get(i4)).longValue());
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof pqh) {
            pqh pqhVar = (pqh) list;
            int i2 = 0;
            while (i < size) {
                pqhVar.g(i);
                i2 += zph.m(pqhVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zph.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zph.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zph.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof pqh) {
            pqh pqhVar = (pqh) list;
            int i2 = 0;
            while (i < size) {
                pqhVar.g(i);
                i2 += zph.m(pqhVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zph.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof srh) {
            srh srhVar = (srh) list;
            int i2 = 0;
            while (i < size) {
                srhVar.g(i);
                i2 += zph.p(srhVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zph.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof pqh) {
            pqh pqhVar = (pqh) list;
            int i2 = 0;
            while (i < size) {
                pqhVar.g(i);
                int i3 = pqhVar.b[i];
                i2 += zph.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += zph.o((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof srh) {
            srh srhVar = (srh) list;
            int i2 = 0;
            while (i < size) {
                srhVar.g(i);
                long j = srhVar.b[i];
                i2 += zph.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += zph.p((longValue << 1) ^ (longValue >> 63));
            i++;
        }
        return i3;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof pqh) {
            pqh pqhVar = (pqh) list;
            int i2 = 0;
            while (i < size) {
                pqhVar.g(i);
                i2 += zph.o(pqhVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zph.o(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof srh) {
            srh srhVar = (srh) list;
            int i2 = 0;
            while (i < size) {
                srhVar.g(i);
                i2 += zph.p(srhVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += zph.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(wsh wshVar, Object obj, Object obj2) {
        wshVar.getClass();
        oqh oqhVar = (oqh) obj;
        vsh vshVar = oqhVar.zzc;
        vsh vshVar2 = ((oqh) obj2).zzc;
        vsh vshVar3 = vsh.e;
        if (!vshVar3.equals(vshVar2)) {
            if (vshVar3.equals(vshVar)) {
                vshVar.getClass();
                vshVar2.getClass();
                int[] copyOf = Arrays.copyOf(vshVar.a, 0);
                System.arraycopy(vshVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(vshVar.b, 0);
                System.arraycopy(vshVar2.b, 0, copyOf2, 0, 0);
                vshVar = new vsh(copyOf, copyOf2, true);
            } else {
                vshVar.getClass();
                if (!vshVar2.equals(vshVar3)) {
                    if (vshVar.d) {
                        System.arraycopy(vshVar2.a, 0, vshVar.a, 0, 0);
                        System.arraycopy(vshVar2.b, 0, vshVar.b, 0, 0);
                    } else {
                        yaf.a();
                        return;
                    }
                }
            }
        }
        oqhVar.zzc = vshVar;
    }

    public static void p(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                zphVar.j(i << 3);
                zphVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zph.m(((Integer) list.get(i4)).intValue());
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        zphVar.j(intValue);
                    } else {
                        zphVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                zphVar.j(i << 3);
                if (intValue2 >= 0) {
                    zphVar.j(intValue2);
                } else {
                    zphVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zph.m(((Integer) list.get(i4)).intValue());
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        zphVar.j(intValue);
                    } else {
                        zphVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                zphVar.j(i << 3);
                if (intValue2 >= 0) {
                    zphVar.j(intValue2);
                } else {
                    zphVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zph.p(((Long) list.get(i4)).longValue());
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, fqh fqhVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            zph zphVar = (zph) fqhVar.a;
            int i2 = 0;
            if (z) {
                zphVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                zphVar.j(i3);
                while (i2 < list.size()) {
                    zphVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                zphVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
