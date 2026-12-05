package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class l0f extends nqe {
    private static Map<Object, l0f> zzd = new ConcurrentHashMap();
    protected ncf zzb;
    private int zzc;

    public l0f() {
        this.zza = 0;
        this.zzb = ncf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, l0f l0fVar, Object... objArr) {
        try {
            return method.invoke(l0fVar, objArr);
        } catch (IllegalAccessException e) {
            ucc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    ucc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static l0f f(Class cls) {
        l0f l0fVar = zzd.get(cls);
        if (l0fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                l0fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                zt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (l0fVar == null) {
            try {
                l0f l0fVar2 = (l0f) ((l0f) gdf.a.allocateInstance(cls)).d(6);
                if (l0fVar2 != null) {
                    zzd.put(cls, l0fVar2);
                    return l0fVar2;
                }
                xob.b();
                return null;
            } catch (InstantiationException e2) {
                rla.l(e2);
                return null;
            }
        }
        return l0fVar;
    }

    public static void g(Class cls, l0f l0fVar) {
        zzd.put(cls, l0fVar);
    }

    public static x1f i() {
        return u0f.d;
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
        c9f c9fVar = c9f.c;
        c9fVar.getClass();
        return c9fVar.a(getClass()).f(this, (l0f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            c9f c9fVar = c9f.c;
            c9fVar.getClass();
            int zzb = c9fVar.a(getClass()).zzb(this);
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
        c9f c9fVar = c9f.c;
        c9fVar.getClass();
        int g = c9fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        pxd.c(this, sb, 0);
        return sb.toString();
    }
}
