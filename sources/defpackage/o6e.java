package defpackage;

import java.util.Arrays;
public abstract class o6e {
    public static final Class a;
    public static final r9e b;
    public static final r9e c;
    public static final r9e d;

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

    public static void a(r9e r9eVar, eud eudVar, eud eudVar2) {
        r9eVar.getClass();
        l9e l9eVar = eudVar.zzjp;
        l9e l9eVar2 = eudVar2.zzjp;
        if (!l9eVar2.equals(l9e.e)) {
            int i = l9eVar.a + l9eVar2.a;
            int[] copyOf = Arrays.copyOf(l9eVar.b, i);
            System.arraycopy(l9eVar2.b, 0, copyOf, l9eVar.a, l9eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(l9eVar.c, i);
            System.arraycopy(l9eVar2.c, 0, copyOf2, l9eVar.a, l9eVar2.a);
            l9eVar = new l9e(i, copyOf, copyOf2, true);
        }
        eudVar.zzjp = l9eVar;
    }

    public static r9e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (r9e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
