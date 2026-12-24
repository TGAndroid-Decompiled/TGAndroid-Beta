package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class q6f extends swe {
    private static Map<Object, q6f> zzd = new ConcurrentHashMap();
    protected tif zzb;
    private int zzc;

    public q6f() {
        this.zza = 0;
        this.zzb = tif.f;
        this.zzc = -1;
    }

    public static Object e(Method method, q6f q6fVar, Object... objArr) {
        try {
            return method.invoke(q6fVar, objArr);
        } catch (IllegalAccessException e) {
            xhc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    xhc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static q6f f(Class cls) {
        q6f q6fVar = zzd.get(cls);
        if (q6fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                q6fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                xu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (q6fVar == null) {
            try {
                q6f q6fVar2 = (q6f) ((q6f) mjf.a.allocateInstance(cls)).d(6);
                if (q6fVar2 != null) {
                    zzd.put(cls, q6fVar2);
                    return q6fVar2;
                }
                cub.a();
                return null;
            } catch (InstantiationException e2) {
                ila.m(e2);
                return null;
            }
        }
        return q6fVar;
    }

    public static void g(Class cls, q6f q6fVar) {
        zzd.put(cls, q6fVar);
    }

    public static c8f i() {
        return z6f.d;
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
        iff iffVar = iff.c;
        iffVar.getClass();
        return iffVar.a(getClass()).e(this, (q6f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            iff iffVar = iff.c;
            iffVar.getClass();
            int zzb = iffVar.a(getClass()).zzb(this);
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
        iff iffVar = iff.c;
        iffVar.getClass();
        int f = iffVar.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        r3e.c(this, sb, 0);
        return sb.toString();
    }
}
