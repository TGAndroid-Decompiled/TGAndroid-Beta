package defpackage;

import java.util.Arrays;
public abstract class p5e {
    public static final Class a;
    public static final s8e b;
    public static final s8e c;
    public static final s8e d;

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

    public static void a(s8e s8eVar, ftd ftdVar, ftd ftdVar2) {
        s8eVar.getClass();
        m8e m8eVar = ftdVar.zzjp;
        m8e m8eVar2 = ftdVar2.zzjp;
        if (!m8eVar2.equals(m8e.e)) {
            int i = m8eVar.a + m8eVar2.a;
            int[] copyOf = Arrays.copyOf(m8eVar.b, i);
            System.arraycopy(m8eVar2.b, 0, copyOf, m8eVar.a, m8eVar2.a);
            Object[] copyOf2 = Arrays.copyOf(m8eVar.c, i);
            System.arraycopy(m8eVar2.c, 0, copyOf2, m8eVar.a, m8eVar2.a);
            m8eVar = new m8e(i, copyOf, copyOf2, true);
        }
        ftdVar.zzjp = m8eVar;
    }

    public static s8e b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (s8e) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
