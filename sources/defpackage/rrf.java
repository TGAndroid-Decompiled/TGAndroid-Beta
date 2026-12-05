package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class rrf extends fqf {
    private static final Map zzb = new ConcurrentHashMap();
    protected ytf zzc;
    private int zzd;

    public rrf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ytf.e;
    }

    public static zrf b(zrf zrfVar) {
        int i;
        int size = zrfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return zrfVar.zzg(i);
    }

    public static Object c(Method method, rrf rrfVar, Object... objArr) {
        try {
            return method.invoke(rrfVar, objArr);
        } catch (IllegalAccessException e) {
            ucc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    ucc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, rrf rrfVar) {
        rrfVar.d();
        zzb.put(cls, rrfVar);
    }

    public static rrf k(Class cls) {
        Map map = zzb;
        rrf rrfVar = (rrf) map.get(cls);
        if (rrfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rrfVar = (rrf) map.get(cls);
            } catch (ClassNotFoundException e) {
                zt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (rrfVar == null) {
            try {
                rrf rrfVar2 = (rrf) ((rrf) cuf.a.allocateInstance(cls)).h(6, null);
                if (rrfVar2 != null) {
                    map.put(cls, rrfVar2);
                    return rrfVar2;
                }
                xob.b();
                return null;
            } catch (InstantiationException e2) {
                rla.l(e2);
                return null;
            }
        }
        return rrfVar;
    }

    @Override
    public final int a(ptf ptfVar) {
        if (g()) {
            int d = ptfVar.d(this);
            if (d >= 0) {
                return d;
            }
            xob.c(io9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = ptfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            xob.c(io9.j(d2, "serialized size must be non-negative, was "));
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
        return mtf.c.a(getClass()).b(this, (rrf) obj);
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

    public abstract Object h(int i, rrf rrfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = mtf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return mtf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = mtf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            xob.c(io9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = mtf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        xob.c(io9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final qrf j() {
        return (qrf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = atf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        atf.c(this, sb, 0);
        return sb.toString();
    }
}
