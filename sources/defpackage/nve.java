package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class nve extends qle {
    private static Map<Object, nve> zzd = new ConcurrentHashMap();
    protected q7f zzb;
    private int zzc;

    public nve() {
        this.zza = 0;
        this.zzb = q7f.f;
        this.zzc = -1;
    }

    public static Object e(Method method, nve nveVar, Object... objArr) {
        try {
            return method.invoke(nveVar, objArr);
        } catch (IllegalAccessException e) {
            okb.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    okb.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static nve f(Class cls) {
        nve nveVar = zzd.get(cls);
        if (nveVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                nveVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (nveVar == null) {
            try {
                nve nveVar2 = (nve) ((nve) j8f.a.allocateInstance(cls)).d(6);
                if (nveVar2 != null) {
                    zzd.put(cls, nveVar2);
                    return nveVar2;
                }
                okb.c();
                return null;
            } catch (InstantiationException e2) {
                ou9.i(e2);
                return null;
            }
        }
        return nveVar;
    }

    public static void g(Class cls, nve nveVar) {
        zzd.put(cls, nveVar);
    }

    public static zwe i() {
        return wve.d;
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
        f4f f4fVar = f4f.c;
        f4fVar.getClass();
        return f4fVar.a(getClass()).f(this, (nve) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            f4f f4fVar = f4f.c;
            f4fVar.getClass();
            int zzb = f4fVar.a(getClass()).zzb(this);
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
        f4f f4fVar = f4f.c;
        f4fVar.getClass();
        int g = f4fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lsd.c(this, sb, 0);
        return sb.toString();
    }
}
