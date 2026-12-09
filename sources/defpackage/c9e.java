package defpackage;

import java.util.Arrays;
public abstract class c9e {
    public static final Class a;
    public static final fce b;
    public static final fce c;
    public static final fce d;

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

    public static void a(fce fceVar, swd swdVar, swd swdVar2) {
        fceVar.getClass();
        zbe zbeVar = swdVar.zzjp;
        zbe zbeVar2 = swdVar2.zzjp;
        if (!zbeVar2.equals(zbe.e)) {
            int i = zbeVar.a + zbeVar2.a;
            int[] copyOf = Arrays.copyOf(zbeVar.b, i);
            System.arraycopy(zbeVar2.b, 0, copyOf, zbeVar.a, zbeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(zbeVar.c, i);
            System.arraycopy(zbeVar2.c, 0, copyOf2, zbeVar.a, zbeVar2.a);
            zbeVar = new zbe(i, copyOf, copyOf2, true);
        }
        swdVar.zzjp = zbeVar;
    }

    public static fce b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (fce) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
