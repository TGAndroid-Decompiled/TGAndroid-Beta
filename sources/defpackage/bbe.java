package defpackage;

import java.util.Arrays;
public abstract class bbe {
    public static final Class a;
    public static final eee b;
    public static final eee c;
    public static final eee d;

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

    public static void a(eee eeeVar, ryd rydVar, ryd rydVar2) {
        eeeVar.getClass();
        yde ydeVar = rydVar.zzjp;
        yde ydeVar2 = rydVar2.zzjp;
        if (!ydeVar2.equals(yde.e)) {
            int i = ydeVar.a + ydeVar2.a;
            int[] copyOf = Arrays.copyOf(ydeVar.b, i);
            System.arraycopy(ydeVar2.b, 0, copyOf, ydeVar.a, ydeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(ydeVar.c, i);
            System.arraycopy(ydeVar2.c, 0, copyOf2, ydeVar.a, ydeVar2.a);
            ydeVar = new yde(i, copyOf, copyOf2, true);
        }
        rydVar.zzjp = ydeVar;
    }

    public static eee b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (eee) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
