package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class puf extends dtf {
    private static final Map zzb = new ConcurrentHashMap();
    protected wwf zzc;
    private int zzd;

    public puf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = wwf.e;
    }

    public static xuf b(xuf xufVar) {
        int i;
        int size = xufVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return xufVar.zzg(i);
    }

    public static Object c(Method method, puf pufVar, Object... objArr) {
        try {
            return method.invoke(pufVar, objArr);
        } catch (IllegalAccessException e) {
            rfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    rfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, puf pufVar) {
        pufVar.d();
        zzb.put(cls, pufVar);
    }

    public static puf k(Class cls) {
        Map map = zzb;
        puf pufVar = (puf) map.get(cls);
        if (pufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                pufVar = (puf) map.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (pufVar == null) {
            try {
                puf pufVar2 = (puf) ((puf) axf.a.allocateInstance(cls)).h(6, null);
                if (pufVar2 != null) {
                    map.put(cls, pufVar2);
                    return pufVar2;
                }
                vrb.a();
                return null;
            } catch (InstantiationException e2) {
                mja.l(e2);
                return null;
            }
        }
        return pufVar;
    }

    @Override
    public final int a(nwf nwfVar) {
        if (g()) {
            int d = nwfVar.d(this);
            if (d >= 0) {
                return d;
            }
            vrb.b(ss9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = nwfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            vrb.b(ss9.j(d2, "serialized size must be non-negative, was "));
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
        return kwf.c.a(getClass()).b(this, (puf) obj);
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

    public abstract Object h(int i, puf pufVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = kwf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return kwf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = kwf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            vrb.b(ss9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = kwf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        vrb.b(ss9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final ouf j() {
        return (ouf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = yvf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        yvf.c(this, sb, 0);
        return sb.toString();
    }
}
