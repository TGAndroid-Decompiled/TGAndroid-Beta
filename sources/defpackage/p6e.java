package defpackage;

import java.util.Arrays;
public abstract class p6e {
    public static final Class a;
    public static final s9e b;
    public static final s9e c;
    public static final s9e d;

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

    public static void a(s9e s9eVar, fud fudVar, fud fudVar2) {
        s9eVar.getClass();
        m9e m9eVar = fudVar.zzjp;
        m9e m9eVar2 = fudVar2.zzjp;
        if (!m9eVar2.equals(m9e.e)) {
            int i = m9eVar.a + m9eVar2.a;
            int[] copyOf = Arrays.copyOf(m9eVar.b, i);
            System.arraycopy(m9eVar2.b, 0, copyOf, m9eVar.a, m9eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(m9eVar.c, i);
            System.arraycopy(m9eVar2.c, 0, copyOf2, m9eVar.a, m9eVar2.a);
            m9eVar = new m9e(i, copyOf, copyOf2, true);
        }
        fudVar.zzjp = m9eVar;
    }

    public static s9e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (s9e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
