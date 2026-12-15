package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class owf {
    public static final Class a;
    public static final xwf b;
    public static final xwf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        xwf xwfVar = null;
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
                xwfVar = (xwf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = xwfVar;
        c = new Object();
    }

    public static void a(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += buf.o((intValue << 1) ^ (intValue >> 31));
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    bufVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                bufVar.j(i << 3);
                bufVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += buf.p((longValue << 1) ^ (longValue >> 63));
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    bufVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                bufVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += buf.o(((Integer) list.get(i4)).intValue());
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                bufVar.j(i << 3);
                bufVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += buf.p(((Long) list.get(i4)).longValue());
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof quf) {
            quf qufVar = (quf) list;
            int i2 = 0;
            while (i < size) {
                qufVar.i(i);
                i2 += buf.m(qufVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += buf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (buf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (buf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof quf) {
            quf qufVar = (quf) list;
            int i2 = 0;
            while (i < size) {
                qufVar.i(i);
                i2 += buf.m(qufVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += buf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof tvf) {
            tvf tvfVar = (tvf) list;
            int i2 = 0;
            while (i < size) {
                tvfVar.i(i);
                i2 += buf.p(tvfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += buf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof quf) {
            quf qufVar = (quf) list;
            int i2 = 0;
            while (i < size) {
                qufVar.i(i);
                int i3 = qufVar.b[i];
                i2 += buf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += buf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof tvf) {
            tvf tvfVar = (tvf) list;
            int i2 = 0;
            while (i < size) {
                tvfVar.i(i);
                long j = tvfVar.b[i];
                i2 += buf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += buf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof quf) {
            quf qufVar = (quf) list;
            int i2 = 0;
            while (i < size) {
                qufVar.i(i);
                i2 += buf.o(qufVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += buf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof tvf) {
            tvf tvfVar = (tvf) list;
            int i2 = 0;
            while (i < size) {
                tvfVar.i(i);
                i2 += buf.p(tvfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += buf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(xwf xwfVar, Object obj, Object obj2) {
        xwfVar.getClass();
        puf pufVar = (puf) obj;
        wwf wwfVar = pufVar.zzc;
        wwf wwfVar2 = ((puf) obj2).zzc;
        wwf wwfVar3 = wwf.e;
        if (!wwfVar3.equals(wwfVar2)) {
            if (wwfVar3.equals(wwfVar)) {
                wwfVar.getClass();
                wwfVar2.getClass();
                int[] copyOf = Arrays.copyOf(wwfVar.a, 0);
                System.arraycopy(wwfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(wwfVar.b, 0);
                System.arraycopy(wwfVar2.b, 0, copyOf2, 0, 0);
                wwfVar = new wwf(copyOf, copyOf2, true);
            } else {
                wwfVar.getClass();
                if (!wwfVar2.equals(wwfVar3)) {
                    if (wwfVar.d) {
                        System.arraycopy(wwfVar2.a, 0, wwfVar.a, 0, 0);
                        System.arraycopy(wwfVar2.b, 0, wwfVar.b, 0, 0);
                    } else {
                        bbd.b();
                        return;
                    }
                }
            }
        }
        pufVar.zzc = wwfVar;
    }

    public static void p(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                bufVar.j(i << 3);
                bufVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += buf.m(((Integer) list.get(i4)).intValue());
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        bufVar.j(intValue);
                    } else {
                        bufVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                bufVar.j(i << 3);
                if (intValue2 >= 0) {
                    bufVar.j(intValue2);
                } else {
                    bufVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += buf.m(((Integer) list.get(i4)).intValue());
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        bufVar.j(intValue);
                    } else {
                        bufVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                bufVar.j(i << 3);
                if (intValue2 >= 0) {
                    bufVar.j(intValue2);
                } else {
                    bufVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += buf.p(((Long) list.get(i4)).longValue());
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, vle vleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            buf bufVar = (buf) vleVar.a;
            int i2 = 0;
            if (z) {
                bufVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                bufVar.j(i3);
                while (i2 < list.size()) {
                    bufVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bufVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
