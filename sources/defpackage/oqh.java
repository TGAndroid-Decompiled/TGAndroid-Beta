package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class oqh extends bph {
    private static final Map zzb = new ConcurrentHashMap();
    protected vsh zzc;
    private int zzd;

    public oqh() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = vsh.e;
    }

    public static wqh b(wqh wqhVar) {
        int i;
        int size = wqhVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return wqhVar.zzg(i);
    }

    public static Object c(Method method, oqh oqhVar, Object... objArr) {
        try {
            return method.invoke(oqhVar, objArr);
        } catch (IllegalAccessException e) {
            zwd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    zwd.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, oqh oqhVar) {
        oqhVar.d();
        zzb.put(cls, oqhVar);
    }

    public static oqh k(Class cls) {
        Map map = zzb;
        oqh oqhVar = (oqh) map.get(cls);
        if (oqhVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                oqhVar = (oqh) map.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (oqhVar == null) {
            try {
                oqh oqhVar2 = (oqh) ((oqh) zsh.a.allocateInstance(cls)).h(6, null);
                if (oqhVar2 != null) {
                    map.put(cls, oqhVar2);
                    return oqhVar2;
                }
                dld.a();
                return null;
            } catch (InstantiationException e2) {
                oga.r(e2);
                return null;
            }
        }
        return oqhVar;
    }

    @Override
    public final int a(msh mshVar) {
        if (g()) {
            int e = mshVar.e(this);
            if (e >= 0) {
                return e;
            }
            dld.b(ayb.i(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = mshVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            dld.b(ayb.i(e2, "serialized size must be non-negative, was "));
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
        return jsh.c.a(getClass()).c(this, (oqh) obj);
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

    public abstract Object h(int i, oqh oqhVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int f = jsh.c.a(getClass()).f(this);
                this.zza = f;
                return f;
            }
            return i;
        }
        return jsh.c.a(getClass()).f(this);
    }

    public final int i() {
        if (g()) {
            int e = jsh.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            dld.b(ayb.i(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = jsh.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        dld.b(ayb.i(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final nqh j() {
        return (nqh) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = xrh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        xrh.c(this, sb, 0);
        return sb.toString();
    }
}
