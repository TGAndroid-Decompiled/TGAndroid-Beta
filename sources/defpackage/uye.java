package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class uye extends xoe {
    private static Map<Object, uye> zzd = new ConcurrentHashMap();
    protected yaf zzb;
    private int zzc;

    public uye() {
        this.zza = 0;
        this.zzb = yaf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, uye uyeVar, Object... objArr) {
        try {
            return method.invoke(uyeVar, objArr);
        } catch (IllegalAccessException e) {
            qkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    qkc.f("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static uye f(Class cls) {
        uye uyeVar = zzd.get(cls);
        if (uyeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uyeVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (uyeVar == null) {
            try {
                uye uyeVar2 = (uye) ((uye) rbf.a.allocateInstance(cls)).d(6);
                if (uyeVar2 != null) {
                    zzd.put(cls, uyeVar2);
                    return uyeVar2;
                }
                jnb.c();
                return null;
            } catch (InstantiationException e2) {
                bqa.k(e2);
                return null;
            }
        }
        return uyeVar;
    }

    public static void g(Class cls, uye uyeVar) {
        zzd.put(cls, uyeVar);
    }

    public static g0f i() {
        return dze.d;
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
        m7f m7fVar = m7f.c;
        m7fVar.getClass();
        return m7fVar.a(getClass()).f(this, (uye) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            m7f m7fVar = m7f.c;
            m7fVar.getClass();
            int zzb = m7fVar.a(getClass()).zzb(this);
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
        m7f m7fVar = m7f.c;
        m7fVar.getClass();
        int g = m7fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        zvd.c(this, sb, 0);
        return sb.toString();
    }
}
