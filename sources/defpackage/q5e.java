package defpackage;

import java.util.Arrays;
public abstract class q5e {
    public static final Class a;
    public static final t8e b;
    public static final t8e c;
    public static final t8e d;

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

    public static void a(t8e t8eVar, gtd gtdVar, gtd gtdVar2) {
        t8eVar.getClass();
        n8e n8eVar = gtdVar.zzjp;
        n8e n8eVar2 = gtdVar2.zzjp;
        if (!n8eVar2.equals(n8e.e)) {
            int i = n8eVar.a + n8eVar2.a;
            int[] copyOf = Arrays.copyOf(n8eVar.b, i);
            System.arraycopy(n8eVar2.b, 0, copyOf, n8eVar.a, n8eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(n8eVar.c, i);
            System.arraycopy(n8eVar2.c, 0, copyOf2, n8eVar.a, n8eVar2.a);
            n8eVar = new n8e(i, copyOf, copyOf2, true);
        }
        gtdVar.zzjp = n8eVar;
    }

    public static t8e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (t8e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
