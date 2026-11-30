package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class bve extends ele {
    private static Map<Object, bve> zzd = new ConcurrentHashMap();
    protected e7f zzb;
    private int zzc;

    public bve() {
        this.zza = 0;
        this.zzb = e7f.f;
        this.zzc = -1;
    }

    public static Object e(Method method, bve bveVar, Object... objArr) {
        try {
            return method.invoke(bveVar, objArr);
        } catch (IllegalAccessException e) {
            wtb.j("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    wtb.j("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static bve f(Class cls) {
        bve bveVar = zzd.get(cls);
        if (bveVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bveVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bveVar == null) {
            try {
                bve bveVar2 = (bve) ((bve) x7f.a.allocateInstance(cls)).d(6);
                if (bveVar2 != null) {
                    zzd.put(cls, bveVar2);
                    return bveVar2;
                }
                wtb.g();
                return null;
            } catch (InstantiationException e2) {
                eu9.l(e2);
                return null;
            }
        }
        return bveVar;
    }

    public static void g(Class cls, bve bveVar) {
        zzd.put(cls, bveVar);
    }

    public static nwe i() {
        return kve.d;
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
        t3f t3fVar = t3f.c;
        t3fVar.getClass();
        return t3fVar.a(getClass()).f(this, (bve) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            t3f t3fVar = t3f.c;
            t3fVar.getClass();
            int zzb = t3fVar.a(getClass()).zzb(this);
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
        t3f t3fVar = t3f.c;
        t3fVar.getClass();
        int g = t3fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        trd.c(this, sb, 0);
        return sb.toString();
    }
}
