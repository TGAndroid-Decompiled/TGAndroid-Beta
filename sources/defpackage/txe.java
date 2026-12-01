package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class txe extends vne {
    private static Map<Object, txe> zzd = new ConcurrentHashMap();
    protected v9f zzb;
    private int zzc;

    public txe() {
        this.zza = 0;
        this.zzb = v9f.f;
        this.zzc = -1;
    }

    public static Object e(Method method, txe txeVar, Object... objArr) {
        try {
            return method.invoke(txeVar, objArr);
        } catch (IllegalAccessException e) {
            hic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    hic.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static txe f(Class cls) {
        txe txeVar = zzd.get(cls);
        if (txeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                txeVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (txeVar == null) {
            try {
                txe txeVar2 = (txe) ((txe) oaf.a.allocateInstance(cls)).d(6);
                if (txeVar2 != null) {
                    zzd.put(cls, txeVar2);
                    return txeVar2;
                }
                nmb.c();
                return null;
            } catch (InstantiationException e2) {
                ska.k(e2);
                return null;
            }
        }
        return txeVar;
    }

    public static void g(Class cls, txe txeVar) {
        zzd.put(cls, txeVar);
    }

    public static fze i() {
        return cye.d;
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
        k6f k6fVar = k6f.c;
        k6fVar.getClass();
        return k6fVar.a(getClass()).f(this, (txe) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            k6f k6fVar = k6f.c;
            k6fVar.getClass();
            int zzb = k6fVar.a(getClass()).zzb(this);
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
        k6f k6fVar = k6f.c;
        k6fVar.getClass();
        int g = k6fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        xud.c(this, sb, 0);
        return sb.toString();
    }
}
