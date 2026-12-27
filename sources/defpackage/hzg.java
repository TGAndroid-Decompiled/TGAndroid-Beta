package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class hzg extends kpg {
    private static Map<Object, hzg> zzd = new ConcurrentHashMap();
    protected jbh zzb;
    private int zzc;

    public hzg() {
        this.zza = 0;
        this.zzb = jbh.f;
        this.zzc = -1;
    }

    public static Object e(Method method, hzg hzgVar, Object... objArr) {
        try {
            return method.invoke(hzgVar, objArr);
        } catch (IllegalAccessException e) {
            zwd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    zwd.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static hzg f(Class cls) {
        hzg hzgVar = zzd.get(cls);
        if (hzgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                hzgVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (hzgVar == null) {
            try {
                hzg hzgVar2 = (hzg) ((hzg) cch.a.allocateInstance(cls)).d(6);
                if (hzgVar2 != null) {
                    zzd.put(cls, hzgVar2);
                    return hzgVar2;
                }
                dld.a();
                return null;
            } catch (InstantiationException e2) {
                oga.r(e2);
                return null;
            }
        }
        return hzgVar;
    }

    public static void g(Class cls, hzg hzgVar) {
        zzd.put(cls, hzgVar);
    }

    public static t0h i() {
        return qzg.d;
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
        z7h z7hVar = z7h.c;
        z7hVar.getClass();
        return z7hVar.a(getClass()).f(this, (hzg) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            z7h z7hVar = z7h.c;
            z7hVar.getClass();
            int zzb = z7hVar.a(getClass()).zzb(this);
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
        z7h z7hVar = z7h.c;
        z7hVar.getClass();
        int g = z7hVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ywf.c(this, sb, 0);
        return sb.toString();
    }
}
