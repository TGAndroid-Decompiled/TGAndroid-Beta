package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class p0f extends sqe {
    private static Map<Object, p0f> zzd = new ConcurrentHashMap();
    protected tcf zzb;
    private int zzc;

    public p0f() {
        this.zza = 0;
        this.zzb = tcf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, p0f p0fVar, Object... objArr) {
        try {
            return method.invoke(p0fVar, objArr);
        } catch (IllegalAccessException e) {
            lec.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    lec.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static p0f f(Class cls) {
        p0f p0fVar = zzd.get(cls);
        if (p0fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                p0fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                du3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (p0fVar == null) {
            try {
                p0f p0fVar2 = (p0f) ((p0f) mdf.a.allocateInstance(cls)).d(6);
                if (p0fVar2 != null) {
                    zzd.put(cls, p0fVar2);
                    return p0fVar2;
                }
                fpb.b();
                return null;
            } catch (InstantiationException e2) {
                dma.k(e2);
                return null;
            }
        }
        return p0fVar;
    }

    public static void g(Class cls, p0f p0fVar) {
        zzd.put(cls, p0fVar);
    }

    public static b2f i() {
        return y0f.d;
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
        h9f h9fVar = h9f.c;
        h9fVar.getClass();
        return h9fVar.a(getClass()).f(this, (p0f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            h9f h9fVar = h9f.c;
            h9fVar.getClass();
            int zzb = h9fVar.a(getClass()).zzb(this);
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
        h9f h9fVar = h9f.c;
        h9fVar.getClass();
        int g = h9fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        uxd.c(this, sb, 0);
        return sb.toString();
    }
}
