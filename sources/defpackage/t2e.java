package defpackage;

import java.util.Arrays;
public abstract class t2e {
    public static final Class a;
    public static final w5e b;
    public static final w5e c;
    public static final w5e d;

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

    public static void a(w5e w5eVar, jqd jqdVar, jqd jqdVar2) {
        w5eVar.getClass();
        q5e q5eVar = jqdVar.zzjp;
        q5e q5eVar2 = jqdVar2.zzjp;
        if (!q5eVar2.equals(q5e.e)) {
            int i = q5eVar.a + q5eVar2.a;
            int[] copyOf = Arrays.copyOf(q5eVar.b, i);
            System.arraycopy(q5eVar2.b, 0, copyOf, q5eVar.a, q5eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(q5eVar.c, i);
            System.arraycopy(q5eVar2.c, 0, copyOf2, q5eVar.a, q5eVar2.a);
            q5eVar = new q5e(i, copyOf, copyOf2, true);
        }
        jqdVar.zzjp = q5eVar;
    }

    public static w5e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (w5e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
