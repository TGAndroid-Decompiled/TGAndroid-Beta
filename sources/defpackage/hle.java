package defpackage;

import java.util.Arrays;
public abstract class hle {
    public static final Class a;
    public static final koe b;
    public static final koe c;
    public static final koe d;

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

    public static void a(koe koeVar, x8e x8eVar, x8e x8eVar2) {
        koeVar.getClass();
        eoe eoeVar = x8eVar.zzjp;
        eoe eoeVar2 = x8eVar2.zzjp;
        if (!eoeVar2.equals(eoe.e)) {
            int i = eoeVar.a + eoeVar2.a;
            int[] copyOf = Arrays.copyOf(eoeVar.b, i);
            System.arraycopy(eoeVar2.b, 0, copyOf, eoeVar.a, eoeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(eoeVar.c, i);
            System.arraycopy(eoeVar2.c, 0, copyOf2, eoeVar.a, eoeVar2.a);
            eoeVar = new eoe(i, copyOf, copyOf2, true);
        }
        x8eVar.zzjp = eoeVar;
    }

    public static koe b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (koe) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
