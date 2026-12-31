package defpackage;

import java.util.Arrays;
public abstract class s8h {
    public static final Class a;
    public static final vbh b;
    public static final vbh c;
    public static final vbh d;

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

    public static void a(vbh vbhVar, kwg kwgVar, kwg kwgVar2) {
        vbhVar.getClass();
        pbh pbhVar = kwgVar.zzjp;
        pbh pbhVar2 = kwgVar2.zzjp;
        if (!pbhVar2.equals(pbh.e)) {
            int i = pbhVar.a + pbhVar2.a;
            int[] copyOf = Arrays.copyOf(pbhVar.b, i);
            System.arraycopy(pbhVar2.b, 0, copyOf, pbhVar.a, pbhVar2.a);
            Object[] copyOf2 = Arrays.copyOf(pbhVar.c, i);
            System.arraycopy(pbhVar2.c, 0, copyOf2, pbhVar.a, pbhVar2.a);
            pbhVar = new pbh(i, copyOf, copyOf2, true);
        }
        kwgVar.zzjp = pbhVar;
    }

    public static vbh b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (vbh) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
