package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class asi extends oqi {
    private static final Map zzb = new ConcurrentHashMap();
    protected hui zzc;
    private int zzd;

    public asi() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = hui.e;
    }

    public static isi b(isi isiVar) {
        int i;
        int size = isiVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return isiVar.zzg(i);
    }

    public static Object c(Method method, asi asiVar, Object... objArr) {
        try {
            return method.invoke(asiVar, objArr);
        } catch (IllegalAccessException e) {
            v8f.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    v8f.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, asi asiVar) {
        asiVar.d();
        zzb.put(cls, asiVar);
    }

    public static asi k(Class cls) {
        Map map = zzb;
        asi asiVar = (asi) map.get(cls);
        if (asiVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                asiVar = (asi) map.get(cls);
            } catch (ClassNotFoundException e) {
                lq3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (asiVar == null) {
            try {
                asi asiVar2 = (asi) ((asi) lui.a.allocateInstance(cls)).h(6, null);
                if (asiVar2 != null) {
                    map.put(cls, asiVar2);
                    return asiVar2;
                }
                une.a();
                return null;
            } catch (InstantiationException e2) {
                qba.p(e2);
                return null;
            }
        }
        return asiVar;
    }

    @Override
    public final int a(yti ytiVar) {
        if (g()) {
            int e = ytiVar.e(this);
            if (e >= 0) {
                return e;
            }
            une.b(loa.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = ytiVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            une.b(loa.k(e2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public final void d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return vti.c.a(getClass()).b(this, (asi) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean g() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public abstract Object h(int i, asi asiVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int f = vti.c.a(getClass()).f(this);
                this.zza = f;
                return f;
            }
            return i;
        }
        return vti.c.a(getClass()).f(this);
    }

    public final int i() {
        if (g()) {
            int e = vti.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            une.b(loa.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = vti.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        une.b(loa.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final zri j() {
        return (zri) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = jti.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        jti.c(this, sb, 0);
        return sb.toString();
    }
}
