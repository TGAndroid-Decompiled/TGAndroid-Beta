package defpackage;

import java.util.Arrays;
public abstract class e8e {
    public static final Class a;
    public static final hbe b;
    public static final hbe c;
    public static final hbe d;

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

    public static void a(hbe hbeVar, uvd uvdVar, uvd uvdVar2) {
        hbeVar.getClass();
        bbe bbeVar = uvdVar.zzjp;
        bbe bbeVar2 = uvdVar2.zzjp;
        if (!bbeVar2.equals(bbe.e)) {
            int i = bbeVar.a + bbeVar2.a;
            int[] copyOf = Arrays.copyOf(bbeVar.b, i);
            System.arraycopy(bbeVar2.b, 0, copyOf, bbeVar.a, bbeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(bbeVar.c, i);
            System.arraycopy(bbeVar2.c, 0, copyOf2, bbeVar.a, bbeVar2.a);
            bbeVar = new bbe(i, copyOf, copyOf2, true);
        }
        uvdVar.zzjp = bbeVar;
    }

    public static hbe b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (hbe) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
