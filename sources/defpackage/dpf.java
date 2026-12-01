package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class dpf extends rnf {
    private static final Map zzb = new ConcurrentHashMap();
    protected krf zzc;
    private int zzd;

    public dpf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = krf.e;
    }

    public static lpf b(lpf lpfVar) {
        int i;
        int size = lpfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return lpfVar.zzg(i);
    }

    public static Object c(Method method, dpf dpfVar, Object... objArr) {
        try {
            return method.invoke(dpfVar, objArr);
        } catch (IllegalAccessException e) {
            nic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nic.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, dpf dpfVar) {
        dpfVar.d();
        zzb.put(cls, dpfVar);
    }

    public static dpf k(Class cls) {
        Map map = zzb;
        dpf dpfVar = (dpf) map.get(cls);
        if (dpfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dpfVar = (dpf) map.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dpfVar == null) {
            try {
                dpf dpfVar2 = (dpf) ((dpf) orf.a.allocateInstance(cls)).h(6, null);
                if (dpfVar2 != null) {
                    map.put(cls, dpfVar2);
                    return dpfVar2;
                }
                rmb.c();
                return null;
            } catch (InstantiationException e2) {
                wka.k(e2);
                return null;
            }
        }
        return dpfVar;
    }

    @Override
    public final int a(brf brfVar) {
        if (g()) {
            int d = brfVar.d(this);
            if (d >= 0) {
                return d;
            }
            rmb.g(nm9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = brfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            rmb.g(nm9.j(d2, "serialized size must be non-negative, was "));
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
        return yqf.c.a(getClass()).b(this, (dpf) obj);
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

    public abstract Object h(int i, dpf dpfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = yqf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return yqf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = yqf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            rmb.g(nm9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = yqf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        rmb.g(nm9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final cpf j() {
        return (cpf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = mqf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        mqf.c(this, sb, 0);
        return sb.toString();
    }
}
