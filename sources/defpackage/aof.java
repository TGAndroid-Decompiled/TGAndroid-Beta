package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class aof extends omf {
    private static final Map zzb = new ConcurrentHashMap();
    protected hqf zzc;
    private int zzd;

    public aof() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = hqf.e;
    }

    public static iof b(iof iofVar) {
        int i;
        int size = iofVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return iofVar.zzg(i);
    }

    public static Object c(Method method, aof aofVar, Object... objArr) {
        try {
            return method.invoke(aofVar, objArr);
        } catch (IllegalAccessException e) {
            fhc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    fhc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, aof aofVar) {
        aofVar.d();
        zzb.put(cls, aofVar);
    }

    public static aof k(Class cls) {
        Map map = zzb;
        aof aofVar = (aof) map.get(cls);
        if (aofVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                aofVar = (aof) map.get(cls);
            } catch (ClassNotFoundException e) {
                js3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (aofVar == null) {
            try {
                aof aofVar2 = (aof) ((aof) lqf.a.allocateInstance(cls)).h(6, null);
                if (aofVar2 != null) {
                    map.put(cls, aofVar2);
                    return aofVar2;
                }
                llb.c();
                return null;
            } catch (InstantiationException e2) {
                qja.k(e2);
                return null;
            }
        }
        return aofVar;
    }

    @Override
    public final int a(ypf ypfVar) {
        if (g()) {
            int d = ypfVar.d(this);
            if (d >= 0) {
                return d;
            }
            llb.g(jl9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = ypfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            llb.g(jl9.j(d2, "serialized size must be non-negative, was "));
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
        return vpf.c.a(getClass()).b(this, (aof) obj);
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

    public abstract Object h(int i, aof aofVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int f = vpf.c.a(getClass()).f(this);
                this.zza = f;
                return f;
            }
            return i;
        }
        return vpf.c.a(getClass()).f(this);
    }

    public final int i() {
        if (g()) {
            int d = vpf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            llb.g(jl9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = vpf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        llb.g(jl9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final znf j() {
        return (znf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = jpf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        jpf.c(this, sb, 0);
        return sb.toString();
    }
}
