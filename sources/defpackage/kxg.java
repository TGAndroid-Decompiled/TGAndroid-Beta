package defpackage;

import java.util.Arrays;
public abstract class kxg {
    public static final Class a;
    public static final n0h b;
    public static final n0h c;
    public static final n0h d;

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

    public static void a(n0h n0hVar, blg blgVar, blg blgVar2) {
        n0hVar.getClass();
        h0h h0hVar = blgVar.zzjp;
        h0h h0hVar2 = blgVar2.zzjp;
        if (!h0hVar2.equals(h0h.e)) {
            int i = h0hVar.a + h0hVar2.a;
            int[] copyOf = Arrays.copyOf(h0hVar.b, i);
            System.arraycopy(h0hVar2.b, 0, copyOf, h0hVar.a, h0hVar2.a);
            Object[] copyOf2 = Arrays.copyOf(h0hVar.c, i);
            System.arraycopy(h0hVar2.c, 0, copyOf2, h0hVar.a, h0hVar2.a);
            h0hVar = new h0h(i, copyOf, copyOf2, true);
        }
        blgVar.zzjp = h0hVar;
    }

    public static n0h b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (n0h) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
