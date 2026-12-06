package defpackage;

import java.util.Arrays;
public abstract class j8e {
    public static final Class a;
    public static final mbe b;
    public static final mbe c;
    public static final mbe d;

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

    public static void a(mbe mbeVar, zvd zvdVar, zvd zvdVar2) {
        mbeVar.getClass();
        gbe gbeVar = zvdVar.zzjp;
        gbe gbeVar2 = zvdVar2.zzjp;
        if (!gbeVar2.equals(gbe.e)) {
            int i = gbeVar.a + gbeVar2.a;
            int[] copyOf = Arrays.copyOf(gbeVar.b, i);
            System.arraycopy(gbeVar2.b, 0, copyOf, gbeVar.a, gbeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(gbeVar.c, i);
            System.arraycopy(gbeVar2.c, 0, copyOf2, gbeVar.a, gbeVar2.a);
            gbeVar = new gbe(i, copyOf, copyOf2, true);
        }
        zvdVar.zzjp = gbeVar;
    }

    public static mbe b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (mbe) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
