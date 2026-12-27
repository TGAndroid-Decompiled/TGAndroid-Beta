package defpackage;

import java.util.Arrays;
public abstract class c7g {
    public static final Class a;
    public static final fag b;
    public static final fag c;
    public static final fag d;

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

    public static void a(fag fagVar, uuf uufVar, uuf uufVar2) {
        fagVar.getClass();
        z9g z9gVar = uufVar.zzjp;
        z9g z9gVar2 = uufVar2.zzjp;
        if (!z9gVar2.equals(z9g.e)) {
            int i = z9gVar.a + z9gVar2.a;
            int[] copyOf = Arrays.copyOf(z9gVar.b, i);
            System.arraycopy(z9gVar2.b, 0, copyOf, z9gVar.a, z9gVar2.a);
            Object[] copyOf2 = Arrays.copyOf(z9gVar.c, i);
            System.arraycopy(z9gVar2.c, 0, copyOf2, z9gVar.a, z9gVar2.a);
            z9gVar = new z9g(i, copyOf, copyOf2, true);
        }
        uufVar.zzjp = z9gVar;
    }

    public static fag b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (fag) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
