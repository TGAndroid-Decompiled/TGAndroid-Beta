package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class h3f extends kte {
    private static Map<Object, h3f> zzd = new ConcurrentHashMap();
    protected kff zzb;
    private int zzc;

    public h3f() {
        this.zza = 0;
        this.zzb = kff.f;
        this.zzc = -1;
    }

    public static Object e(Method method, h3f h3fVar, Object... objArr) {
        try {
            return method.invoke(h3fVar, objArr);
        } catch (IllegalAccessException e) {
            rfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    rfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static h3f f(Class cls) {
        h3f h3fVar = zzd.get(cls);
        if (h3fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                h3fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (h3fVar == null) {
            try {
                h3f h3fVar2 = (h3f) ((h3f) dgf.a.allocateInstance(cls)).d(6);
                if (h3fVar2 != null) {
                    zzd.put(cls, h3fVar2);
                    return h3fVar2;
                }
                vrb.a();
                return null;
            } catch (InstantiationException e2) {
                mja.l(e2);
                return null;
            }
        }
        return h3fVar;
    }

    public static void g(Class cls, h3f h3fVar) {
        zzd.put(cls, h3fVar);
    }

    public static t4f i() {
        return q3f.d;
    }

    @Override
    public final void b(int i) {
        this.zzc = i;
    }

    @Override
    public final int c() {
        return this.zzc;
    }

    public abstract Object d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zbf zbfVar = zbf.c;
        zbfVar.getClass();
        return zbfVar.a(getClass()).f(this, (h3f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            zbf zbfVar = zbf.c;
            zbfVar.getClass();
            int zzb = zbfVar.a(getClass()).zzb(this);
            this.zzc = zzb;
            return zzb;
        }
        return i;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        zbf zbfVar = zbf.c;
        zbfVar.getClass();
        int g = zbfVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        m0e.c(this, sb, 0);
        return sb.toString();
    }
}
