package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class qsf extends erf {
    private static final Map zzb = new ConcurrentHashMap();
    protected xuf zzc;
    private int zzd;

    public qsf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = xuf.e;
    }

    public static ysf b(ysf ysfVar) {
        int i;
        int size = ysfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return ysfVar.zzg(i);
    }

    public static Object c(Method method, qsf qsfVar, Object... objArr) {
        try {
            return method.invoke(qsfVar, objArr);
        } catch (IllegalAccessException e) {
            ffc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    ffc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, qsf qsfVar) {
        qsfVar.d();
        zzb.put(cls, qsfVar);
    }

    public static qsf k(Class cls) {
        Map map = zzb;
        qsf qsfVar = (qsf) map.get(cls);
        if (qsfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                qsfVar = (qsf) map.get(cls);
            } catch (ClassNotFoundException e) {
                hu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (qsfVar == null) {
            try {
                qsf qsfVar2 = (qsf) ((qsf) bvf.a.allocateInstance(cls)).h(6, null);
                if (qsfVar2 != null) {
                    map.put(cls, qsfVar2);
                    return qsfVar2;
                }
                bqb.b();
                return null;
            } catch (InstantiationException e2) {
                zma.k(e2);
                return null;
            }
        }
        return qsfVar;
    }

    @Override
    public final int a(ouf oufVar) {
        if (g()) {
            int e = oufVar.e(this);
            if (e >= 0) {
                return e;
            }
            bqb.d(op9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = oufVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            bqb.d(op9.k(e2, "serialized size must be non-negative, was "));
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
        return luf.c.a(getClass()).b(this, (qsf) obj);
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

    public abstract Object h(int i, qsf qsfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int f = luf.c.a(getClass()).f(this);
                this.zza = f;
                return f;
            }
            return i;
        }
        return luf.c.a(getClass()).f(this);
    }

    public final int i() {
        if (g()) {
            int e = luf.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            bqb.d(op9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = luf.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        bqb.d(op9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final psf j() {
        return (psf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ztf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ztf.c(this, sb, 0);
        return sb.toString();
    }
}
