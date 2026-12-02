package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class dqf extends rof {
    private static final Map zzb = new ConcurrentHashMap();
    protected ksf zzc;
    private int zzd;

    public dqf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ksf.e;
    }

    public static lqf b(lqf lqfVar) {
        int i;
        int size = lqfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return lqfVar.zzg(i);
    }

    public static Object c(Method method, dqf dqfVar, Object... objArr) {
        try {
            return method.invoke(dqfVar, objArr);
        } catch (IllegalAccessException e) {
            rkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    rkc.f("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, dqf dqfVar) {
        dqfVar.d();
        zzb.put(cls, dqfVar);
    }

    public static dqf k(Class cls) {
        Map map = zzb;
        dqf dqfVar = (dqf) map.get(cls);
        if (dqfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dqfVar = (dqf) map.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dqfVar == null) {
            try {
                dqf dqfVar2 = (dqf) ((dqf) osf.a.allocateInstance(cls)).h(6, null);
                if (dqfVar2 != null) {
                    map.put(cls, dqfVar2);
                    return dqfVar2;
                }
                knb.c();
                return null;
            } catch (InstantiationException e2) {
                cqa.k(e2);
                return null;
            }
        }
        return dqfVar;
    }

    @Override
    public final int a(bsf bsfVar) {
        if (g()) {
            int d = bsfVar.d(this);
            if (d >= 0) {
                return d;
            }
            knb.g(dn9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = bsfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            knb.g(dn9.k(d2, "serialized size must be non-negative, was "));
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
        return yrf.c.a(getClass()).b(this, (dqf) obj);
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

    public abstract Object h(int i, dqf dqfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = yrf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return yrf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = yrf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            knb.g(dn9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = yrf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        knb.g(dn9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final cqf j() {
        return (cqf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = mrf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        mrf.c(this, sb, 0);
        return sb.toString();
    }
}
