package defpackage;

import java.util.Arrays;
public abstract class nme {
    public static final Class a;
    public static final qpe b;
    public static final qpe c;
    public static final qpe d;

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

    public static void a(qpe qpeVar, eae eaeVar, eae eaeVar2) {
        qpeVar.getClass();
        kpe kpeVar = eaeVar.zzjp;
        kpe kpeVar2 = eaeVar2.zzjp;
        if (!kpeVar2.equals(kpe.e)) {
            int i = kpeVar.a + kpeVar2.a;
            int[] copyOf = Arrays.copyOf(kpeVar.b, i);
            System.arraycopy(kpeVar2.b, 0, copyOf, kpeVar.a, kpeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(kpeVar.c, i);
            System.arraycopy(kpeVar2.c, 0, copyOf2, kpeVar.a, kpeVar2.a);
            kpeVar = new kpe(i, copyOf, copyOf2, true);
        }
        eaeVar.zzjp = kpeVar;
    }

    public static qpe b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (qpe) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
