package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class j1f extends lre {
    private static Map<Object, j1f> zzd = new ConcurrentHashMap();
    protected mdf zzb;
    private int zzc;

    public j1f() {
        this.zza = 0;
        this.zzb = mdf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, j1f j1fVar, Object... objArr) {
        try {
            return method.invoke(j1fVar, objArr);
        } catch (IllegalAccessException e) {
            ffc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    ffc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static j1f f(Class cls) {
        j1f j1fVar = zzd.get(cls);
        if (j1fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                j1fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                hu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (j1fVar == null) {
            try {
                j1f j1fVar2 = (j1f) ((j1f) fef.a.allocateInstance(cls)).d(6);
                if (j1fVar2 != null) {
                    zzd.put(cls, j1fVar2);
                    return j1fVar2;
                }
                bqb.b();
                return null;
            } catch (InstantiationException e2) {
                zma.k(e2);
                return null;
            }
        }
        return j1fVar;
    }

    public static void g(Class cls, j1f j1fVar) {
        zzd.put(cls, j1fVar);
    }

    public static v2f i() {
        return s1f.d;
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
        baf bafVar = baf.c;
        bafVar.getClass();
        return bafVar.a(getClass()).f(this, (j1f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            baf bafVar = baf.c;
            bafVar.getClass();
            int zzb = bafVar.a(getClass()).zzb(this);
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
        baf bafVar = baf.c;
        bafVar.getClass();
        int g = bafVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        nyd.c(this, sb, 0);
        return sb.toString();
    }
}
