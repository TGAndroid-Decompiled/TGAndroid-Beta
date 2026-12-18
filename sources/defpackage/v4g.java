package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class v4g extends j3g {
    private static final Map zzb = new ConcurrentHashMap();
    protected c7g zzc;
    private int zzd;

    public v4g() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = c7g.e;
    }

    public static d5g b(d5g d5gVar) {
        int i;
        int size = d5gVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return d5gVar.zzg(i);
    }

    public static Object c(Method method, v4g v4gVar, Object... objArr) {
        try {
            return method.invoke(v4gVar, objArr);
        } catch (IllegalAccessException e) {
            nhc.k("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nhc.k("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, v4g v4gVar) {
        v4gVar.d();
        zzb.put(cls, v4gVar);
    }

    public static v4g k(Class cls) {
        Map map = zzb;
        v4g v4gVar = (v4g) map.get(cls);
        if (v4gVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                v4gVar = (v4g) map.get(cls);
            } catch (ClassNotFoundException e) {
                au3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (v4gVar == null) {
            try {
                v4g v4gVar2 = (v4g) ((v4g) g7g.a.allocateInstance(cls)).h(6, null);
                if (v4gVar2 != null) {
                    map.put(cls, v4gVar2);
                    return v4gVar2;
                }
                wzb.a();
                return null;
            } catch (InstantiationException e2) {
                ffa.o(e2);
                return null;
            }
        }
        return v4gVar;
    }

    @Override
    public final int a(t6g t6gVar) {
        if (g()) {
            int d = t6gVar.d(this);
            if (d >= 0) {
                return d;
            }
            wzb.b(le9.l(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = t6gVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            wzb.b(le9.l(d2, "serialized size must be non-negative, was "));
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
        return q6g.c.a(getClass()).b(this, (v4g) obj);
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

    public abstract Object h(int i, v4g v4gVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = q6g.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return q6g.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = q6g.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            wzb.b(le9.l(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = q6g.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        wzb.b(le9.l(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final u4g j() {
        return (u4g) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = e6g.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        e6g.c(this, sb, 0);
        return sb.toString();
    }
}
