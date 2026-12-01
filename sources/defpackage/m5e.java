package defpackage;

import java.util.Arrays;
public abstract class m5e {
    public static final Class a;
    public static final p8e b;
    public static final p8e c;
    public static final p8e d;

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

    public static void a(p8e p8eVar, ctd ctdVar, ctd ctdVar2) {
        p8eVar.getClass();
        j8e j8eVar = ctdVar.zzjp;
        j8e j8eVar2 = ctdVar2.zzjp;
        if (!j8eVar2.equals(j8e.e)) {
            int i = j8eVar.a + j8eVar2.a;
            int[] copyOf = Arrays.copyOf(j8eVar.b, i);
            System.arraycopy(j8eVar2.b, 0, copyOf, j8eVar.a, j8eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(j8eVar.c, i);
            System.arraycopy(j8eVar2.c, 0, copyOf2, j8eVar.a, j8eVar2.a);
            j8eVar = new j8e(i, copyOf, copyOf2, true);
        }
        ctdVar.zzjp = j8eVar;
    }

    public static p8e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (p8e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
