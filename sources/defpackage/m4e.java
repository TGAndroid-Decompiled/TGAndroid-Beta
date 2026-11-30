package defpackage;

import java.util.Arrays;
public abstract class m4e {
    public static final Class a;
    public static final p7e b;
    public static final p7e c;
    public static final p7e d;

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

    public static void a(p7e p7eVar, bsd bsdVar, bsd bsdVar2) {
        p7eVar.getClass();
        j7e j7eVar = bsdVar.zzjp;
        j7e j7eVar2 = bsdVar2.zzjp;
        if (!j7eVar2.equals(j7e.e)) {
            int i = j7eVar.a + j7eVar2.a;
            int[] copyOf = Arrays.copyOf(j7eVar.b, i);
            System.arraycopy(j7eVar2.b, 0, copyOf, j7eVar.a, j7eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(j7eVar.c, i);
            System.arraycopy(j7eVar2.c, 0, copyOf2, j7eVar.a, j7eVar2.a);
            j7eVar = new j7e(i, copyOf, copyOf2, true);
        }
        bsdVar.zzjp = j7eVar;
    }

    public static p7e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (p7e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
