package defpackage;

import java.util.Arrays;
public abstract class v8e {
    public static final Class a;
    public static final ybe b;
    public static final ybe c;
    public static final ybe d;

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

    public static void a(ybe ybeVar, lwd lwdVar, lwd lwdVar2) {
        ybeVar.getClass();
        sbe sbeVar = lwdVar.zzjp;
        sbe sbeVar2 = lwdVar2.zzjp;
        if (!sbeVar2.equals(sbe.e)) {
            int i = sbeVar.a + sbeVar2.a;
            int[] copyOf = Arrays.copyOf(sbeVar.b, i);
            System.arraycopy(sbeVar2.b, 0, copyOf, sbeVar.a, sbeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(sbeVar.c, i);
            System.arraycopy(sbeVar2.c, 0, copyOf2, sbeVar.a, sbeVar2.a);
            sbeVar = new sbe(i, copyOf, copyOf2, true);
        }
        lwdVar.zzjp = sbeVar;
    }

    public static ybe b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (ybe) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
