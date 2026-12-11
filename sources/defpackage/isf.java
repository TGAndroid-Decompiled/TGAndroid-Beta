package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class isf extends wqf {
    private static final Map zzb = new ConcurrentHashMap();
    protected puf zzc;
    private int zzd;

    public isf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = puf.e;
    }

    public static qsf b(qsf qsfVar) {
        int i;
        int size = qsfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return qsfVar.zzg(i);
    }

    public static Object c(Method method, isf isfVar, Object... objArr) {
        try {
            return method.invoke(isfVar, objArr);
        } catch (IllegalAccessException e) {
            odc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    odc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, isf isfVar) {
        isfVar.d();
        zzb.put(cls, isfVar);
    }

    public static isf k(Class cls) {
        Map map = zzb;
        isf isfVar = (isf) map.get(cls);
        if (isfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                isfVar = (isf) map.get(cls);
            } catch (ClassNotFoundException e) {
                fu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (isfVar == null) {
            try {
                isf isfVar2 = (isf) ((isf) tuf.a.allocateInstance(cls)).h(6, null);
                if (isfVar2 != null) {
                    map.put(cls, isfVar2);
                    return isfVar2;
                }
                xpb.b();
                return null;
            } catch (InstantiationException e2) {
                sma.l(e2);
                return null;
            }
        }
        return isfVar;
    }

    @Override
    public final int a(guf gufVar) {
        if (g()) {
            int d = gufVar.d(this);
            if (d >= 0) {
                return d;
            }
            xpb.d(gp9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = gufVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            xpb.d(gp9.k(d2, "serialized size must be non-negative, was "));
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
        return duf.c.a(getClass()).b(this, (isf) obj);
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

    public abstract Object h(int i, isf isfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = duf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return duf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = duf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            xpb.d(gp9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = duf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        xpb.d(gp9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final hsf j() {
        return (hsf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = rtf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        rtf.c(this, sb, 0);
        return sb.toString();
    }
}
