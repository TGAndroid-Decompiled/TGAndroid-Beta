package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class a1f extends dre {
    private static Map<Object, a1f> zzd = new ConcurrentHashMap();
    protected edf zzb;
    private int zzc;

    public a1f() {
        this.zza = 0;
        this.zzb = edf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, a1f a1fVar, Object... objArr) {
        try {
            return method.invoke(a1fVar, objArr);
        } catch (IllegalAccessException e) {
            odc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    odc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static a1f f(Class cls) {
        a1f a1fVar = zzd.get(cls);
        if (a1fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                a1fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                fu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (a1fVar == null) {
            try {
                a1f a1fVar2 = (a1f) ((a1f) xdf.a.allocateInstance(cls)).d(6);
                if (a1fVar2 != null) {
                    zzd.put(cls, a1fVar2);
                    return a1fVar2;
                }
                xpb.b();
                return null;
            } catch (InstantiationException e2) {
                sma.l(e2);
                return null;
            }
        }
        return a1fVar;
    }

    public static void g(Class cls, a1f a1fVar) {
        zzd.put(cls, a1fVar);
    }

    public static m2f i() {
        return j1f.d;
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
        s9f s9fVar = s9f.c;
        s9fVar.getClass();
        return s9fVar.a(getClass()).f(this, (a1f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            s9f s9fVar = s9f.c;
            s9fVar.getClass();
            int zzb = s9fVar.a(getClass()).zzb(this);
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
        s9f s9fVar = s9f.c;
        s9fVar.getClass();
        int g = s9fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        gyd.c(this, sb, 0);
        return sb.toString();
    }
}
