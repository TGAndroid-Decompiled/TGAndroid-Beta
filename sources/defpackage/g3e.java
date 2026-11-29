package defpackage;

import java.util.Arrays;
public abstract class g3e {
    public static final Class a;
    public static final j6e b;
    public static final j6e c;
    public static final j6e d;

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

    public static void a(j6e j6eVar, vqd vqdVar, vqd vqdVar2) {
        j6eVar.getClass();
        d6e d6eVar = vqdVar.zzjp;
        d6e d6eVar2 = vqdVar2.zzjp;
        if (!d6eVar2.equals(d6e.e)) {
            int i = d6eVar.a + d6eVar2.a;
            int[] copyOf = Arrays.copyOf(d6eVar.b, i);
            System.arraycopy(d6eVar2.b, 0, copyOf, d6eVar.a, d6eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(d6eVar.c, i);
            System.arraycopy(d6eVar2.c, 0, copyOf2, d6eVar.a, d6eVar2.a);
            d6eVar = new d6e(i, copyOf, copyOf2, true);
        }
        vqdVar.zzjp = d6eVar;
    }

    public static j6e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (j6e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
