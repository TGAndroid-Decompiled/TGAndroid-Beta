package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class imf extends wkf {
    private static final Map zzb = new ConcurrentHashMap();
    protected pof zzc;
    private int zzd;

    public imf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = pof.e;
    }

    public static qmf b(qmf qmfVar) {
        int i;
        int size = qmfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return qmfVar.zzg(i);
    }

    public static Object c(Method method, imf imfVar, Object... objArr) {
        try {
            return method.invoke(imfVar, objArr);
        } catch (IllegalAccessException e) {
            wtb.j("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    wtb.j("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, imf imfVar) {
        imfVar.d();
        zzb.put(cls, imfVar);
    }

    public static imf k(Class cls) {
        Map map = zzb;
        imf imfVar = (imf) map.get(cls);
        if (imfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                imfVar = (imf) map.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (imfVar == null) {
            try {
                imf imfVar2 = (imf) ((imf) tof.a.allocateInstance(cls)).h(6, null);
                if (imfVar2 != null) {
                    map.put(cls, imfVar2);
                    return imfVar2;
                }
                wtb.g();
                return null;
            } catch (InstantiationException e2) {
                eu9.l(e2);
                return null;
            }
        }
        return imfVar;
    }

    @Override
    public final int a(gof gofVar) {
        if (g()) {
            int d = gofVar.d(this);
            if (d >= 0) {
                return d;
            }
            wtb.i(ck9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = gofVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            wtb.i(ck9.k(d2, "serialized size must be non-negative, was "));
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
        return dof.c.a(getClass()).b(this, (imf) obj);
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

    public abstract Object h(int i, imf imfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = dof.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return dof.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = dof.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            wtb.i(ck9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = dof.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        wtb.i(ck9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final hmf j() {
        return (hmf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = rnf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        rnf.c(this, sb, 0);
        return sb.toString();
    }
}
