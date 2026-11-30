package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class uwe extends wme {
    private static Map<Object, uwe> zzd = new ConcurrentHashMap();
    protected w8f zzb;
    private int zzc;

    public uwe() {
        this.zza = 0;
        this.zzb = w8f.f;
        this.zzc = -1;
    }

    public static Object e(Method method, uwe uweVar, Object... objArr) {
        try {
            return method.invoke(uweVar, objArr);
        } catch (IllegalAccessException e) {
            fhc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    fhc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static uwe f(Class cls) {
        uwe uweVar = zzd.get(cls);
        if (uweVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uweVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                js3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (uweVar == null) {
            try {
                uwe uweVar2 = (uwe) ((uwe) p9f.a.allocateInstance(cls)).d(6);
                if (uweVar2 != null) {
                    zzd.put(cls, uweVar2);
                    return uweVar2;
                }
                llb.c();
                return null;
            } catch (InstantiationException e2) {
                qja.k(e2);
                return null;
            }
        }
        return uweVar;
    }

    public static void g(Class cls, uwe uweVar) {
        zzd.put(cls, uweVar);
    }

    public static gye i() {
        return dxe.d;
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
        l5f l5fVar = l5f.c;
        l5fVar.getClass();
        return l5fVar.a(getClass()).f(this, (uwe) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            l5f l5fVar = l5f.c;
            l5fVar.getClass();
            int zzb = l5fVar.a(getClass()).zzb(this);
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
        l5f l5fVar = l5f.c;
        l5fVar.getClass();
        int g = l5fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        wtd.c(this, sb, 0);
        return sb.toString();
    }
}
