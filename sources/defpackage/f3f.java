package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class f3f extends ite {
    private static Map<Object, f3f> zzd = new ConcurrentHashMap();
    protected iff zzb;
    private int zzc;

    public f3f() {
        this.zza = 0;
        this.zzb = iff.f;
        this.zzc = -1;
    }

    public static Object e(Method method, f3f f3fVar, Object... objArr) {
        try {
            return method.invoke(f3fVar, objArr);
        } catch (IllegalAccessException e) {
            pfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    pfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static f3f f(Class cls) {
        f3f f3fVar = zzd.get(cls);
        if (f3fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f3fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (f3fVar == null) {
            try {
                f3f f3fVar2 = (f3f) ((f3f) bgf.a.allocateInstance(cls)).d(6);
                if (f3fVar2 != null) {
                    zzd.put(cls, f3fVar2);
                    return f3fVar2;
                }
                trb.a();
                return null;
            } catch (InstantiationException e2) {
                kja.l(e2);
                return null;
            }
        }
        return f3fVar;
    }

    public static void g(Class cls, f3f f3fVar) {
        zzd.put(cls, f3fVar);
    }

    public static r4f i() {
        return o3f.d;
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
        xbf xbfVar = xbf.c;
        xbfVar.getClass();
        return xbfVar.a(getClass()).f(this, (f3f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            xbf xbfVar = xbf.c;
            xbfVar.getClass();
            int zzb = xbfVar.a(getClass()).zzb(this);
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
        xbf xbfVar = xbf.c;
        xbfVar.getClass();
        int g = xbfVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        k0e.c(this, sb, 0);
        return sb.toString();
    }
}
