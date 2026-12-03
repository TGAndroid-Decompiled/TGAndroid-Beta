package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class cqf extends qof {
    private static final Map zzb = new ConcurrentHashMap();
    protected jsf zzc;
    private int zzd;

    public cqf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = jsf.e;
    }

    public static kqf b(kqf kqfVar) {
        int i;
        int size = kqfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return kqfVar.zzg(i);
    }

    public static Object c(Method method, cqf cqfVar, Object... objArr) {
        try {
            return method.invoke(cqfVar, objArr);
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

    public static void e(Class cls, cqf cqfVar) {
        cqfVar.d();
        zzb.put(cls, cqfVar);
    }

    public static cqf k(Class cls) {
        Map map = zzb;
        cqf cqfVar = (cqf) map.get(cls);
        if (cqfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                cqfVar = (cqf) map.get(cls);
            } catch (ClassNotFoundException e) {
                yt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (cqfVar == null) {
            try {
                cqf cqfVar2 = (cqf) ((cqf) nsf.a.allocateInstance(cls)).h(6, null);
                if (cqfVar2 != null) {
                    map.put(cls, cqfVar2);
                    return cqfVar2;
                }
                knb.c();
                return null;
            } catch (InstantiationException e2) {
                cqa.k(e2);
                return null;
            }
        }
        return cqfVar;
    }

    @Override
    public final int a(asf asfVar) {
        if (g()) {
            int d = asfVar.d(this);
            if (d >= 0) {
                return d;
            }
            knb.g(ep9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = asfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            knb.g(ep9.j(d2, "serialized size must be non-negative, was "));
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
        return xrf.c.a(getClass()).b(this, (cqf) obj);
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

    public abstract Object h(int i, cqf cqfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = xrf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return xrf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = xrf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            knb.g(ep9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = xrf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        knb.g(ep9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final bqf j() {
        return (bqf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = lrf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lrf.c(this, sb, 0);
        return sb.toString();
    }
}
