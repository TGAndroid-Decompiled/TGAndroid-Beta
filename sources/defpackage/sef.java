package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class sef extends v4f {
    private static Map<Object, sef> zzd = new ConcurrentHashMap();
    protected uqf zzb;
    private int zzc;

    public sef() {
        this.zza = 0;
        this.zzb = uqf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, sef sefVar, Object... objArr) {
        try {
            return method.invoke(sefVar, objArr);
        } catch (IllegalAccessException e) {
            qac.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    qac.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static sef f(Class cls) {
        sef sefVar = zzd.get(cls);
        if (sefVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                sefVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                fv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (sefVar == null) {
            try {
                sef sefVar2 = (sef) ((sef) nrf.a.allocateInstance(cls)).d(6);
                if (sefVar2 != null) {
                    zzd.put(cls, sefVar2);
                    return sefVar2;
                }
                qac.e();
                return null;
            } catch (InstantiationException e2) {
                wfa.q(e2);
                return null;
            }
        }
        return sefVar;
    }

    public static void g(Class cls, sef sefVar) {
        zzd.put(cls, sefVar);
    }

    public static egf i() {
        return bff.d;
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
        jnf jnfVar = jnf.c;
        jnfVar.getClass();
        return jnfVar.a(getClass()).f(this, (sef) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            jnf jnfVar = jnf.c;
            jnfVar.getClass();
            int zzb = jnfVar.a(getClass()).zzb(this);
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
        jnf jnfVar = jnf.c;
        jnfVar.getClass();
        int g = jnfVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ice.c(this, sb, 0);
        return sb.toString();
    }
}
