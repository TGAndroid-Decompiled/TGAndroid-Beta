package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class p6f extends swe {
    private static Map<Object, p6f> zzd = new ConcurrentHashMap();
    protected sif zzb;
    private int zzc;

    public p6f() {
        this.zza = 0;
        this.zzb = sif.f;
        this.zzc = -1;
    }

    public static Object e(Method method, p6f p6fVar, Object... objArr) {
        try {
            return method.invoke(p6fVar, objArr);
        } catch (IllegalAccessException e) {
            gic.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    gic.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static p6f f(Class cls) {
        p6f p6fVar = zzd.get(cls);
        if (p6fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                p6fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                xu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (p6fVar == null) {
            try {
                p6f p6fVar2 = (p6f) ((p6f) ljf.a.allocateInstance(cls)).d(6);
                if (p6fVar2 != null) {
                    zzd.put(cls, p6fVar2);
                    return p6fVar2;
                }
                cub.a();
                return null;
            } catch (InstantiationException e2) {
                ila.m(e2);
                return null;
            }
        }
        return p6fVar;
    }

    public static void g(Class cls, p6f p6fVar) {
        zzd.put(cls, p6fVar);
    }

    public static b8f i() {
        return y6f.d;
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
        hff hffVar = hff.c;
        hffVar.getClass();
        return hffVar.a(getClass()).e(this, (p6f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            hff hffVar = hff.c;
            hffVar.getClass();
            int zzb = hffVar.a(getClass()).zzb(this);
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
        hff hffVar = hff.c;
        hffVar.getClass();
        int f = hffVar.a(getClass()).f(this);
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
