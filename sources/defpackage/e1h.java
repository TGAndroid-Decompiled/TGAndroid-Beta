package defpackage;

import java.util.Arrays;
public abstract class e1h {
    public static final Class a;
    public static final h4h b;
    public static final h4h c;
    public static final h4h d;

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

    public static void a(h4h h4hVar, vog vogVar, vog vogVar2) {
        h4hVar.getClass();
        b4h b4hVar = vogVar.zzjp;
        b4h b4hVar2 = vogVar2.zzjp;
        if (!b4hVar2.equals(b4h.e)) {
            int i = b4hVar.a + b4hVar2.a;
            int[] copyOf = Arrays.copyOf(b4hVar.b, i);
            System.arraycopy(b4hVar2.b, 0, copyOf, b4hVar.a, b4hVar2.a);
            Object[] copyOf2 = Arrays.copyOf(b4hVar.c, i);
            System.arraycopy(b4hVar2.c, 0, copyOf2, b4hVar.a, b4hVar2.a);
            b4hVar = new b4h(i, copyOf, copyOf2, true);
        }
        vogVar.zzjp = b4hVar;
    }

    public static h4h b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (h4h) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
