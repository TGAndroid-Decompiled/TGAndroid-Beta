package defpackage;

import java.util.Arrays;
public abstract class jee {
    public static final Class a;
    public static final nhe b;
    public static final nhe c;
    public static final nhe d;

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

    public static void a(nhe nheVar, b2e b2eVar, b2e b2eVar2) {
        nheVar.getClass();
        hhe hheVar = b2eVar.zzjp;
        hhe hheVar2 = b2eVar2.zzjp;
        if (!hheVar2.equals(hhe.e)) {
            int i = hheVar.a + hheVar2.a;
            int[] copyOf = Arrays.copyOf(hheVar.b, i);
            System.arraycopy(hheVar2.b, 0, copyOf, hheVar.a, hheVar2.a);
            Object[] copyOf2 = Arrays.copyOf(hheVar.c, i);
            System.arraycopy(hheVar2.c, 0, copyOf2, hheVar.a, hheVar2.a);
            hheVar = new hhe(i, copyOf, copyOf2, true);
        }
        b2eVar.zzjp = hheVar;
    }

    public static nhe b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (nhe) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
