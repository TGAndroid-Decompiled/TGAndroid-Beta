package defpackage;

import java.util.Arrays;
public abstract class nae {
    public static final Class a;
    public static final qde b;
    public static final qde c;
    public static final qde d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = b(false);
        c = b(true);
        d = new Object();
    }

    public static void a(qde qdeVar, dyd dydVar, dyd dydVar2) {
        qdeVar.getClass();
        kde kdeVar = dydVar.zzjp;
        kde kdeVar2 = dydVar2.zzjp;
        if (!kdeVar2.equals(kde.e)) {
            int i = kdeVar.a + kdeVar2.a;
            int[] copyOf = Arrays.copyOf(kdeVar.b, i);
            System.arraycopy(kdeVar2.b, 0, copyOf, kdeVar.a, kdeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(kdeVar.c, i);
            System.arraycopy(kdeVar2.c, 0, copyOf2, kdeVar.a, kdeVar2.a);
            kdeVar = new kde(i, copyOf, copyOf2, true);
        }
        dydVar.zzjp = kdeVar;
    }

    public static qde b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (qde) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
