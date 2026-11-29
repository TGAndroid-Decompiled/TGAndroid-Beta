package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class dae extends szd {
    private static final Map zzb = new ConcurrentHashMap();
    protected ime zzc;
    private int zzd;

    public dae() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ime.f;
    }

    public static final boolean c(dae daeVar, boolean z) {
        byte byteValue = ((Byte) daeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = jie.c.a(daeVar.getClass()).d(daeVar);
        if (z) {
            daeVar.d(2);
        }
        return d;
    }

    public static dae h(Class cls) {
        Map map = zzb;
        dae daeVar = (dae) map.get(cls);
        if (daeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                daeVar = (dae) map.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (daeVar == null) {
            try {
                dae daeVar2 = (dae) ((dae) nne.a.allocateInstance(cls)).d(6);
                if (daeVar2 != null) {
                    map.put(cls, daeVar2);
                    return daeVar2;
                }
                okb.c();
                return null;
            } catch (InstantiationException e2) {
                ou9.i(e2);
                return null;
            }
        }
        return daeVar;
    }

    public static Object i(Method method, dae daeVar, Object... objArr) {
        try {
            return method.invoke(daeVar, objArr);
        } catch (IllegalAccessException e) {
            okb.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    okb.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, dae daeVar) {
        daeVar.j();
        zzb.put(cls, daeVar);
    }

    @Override
    public final int b(bje bjeVar) {
        if (m()) {
            int f = bjeVar.f(this);
            if (f >= 0) {
                return f;
            }
            okb.g(mk9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = bjeVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            okb.g(mk9.k(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = jie.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            okb.g(mk9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = jie.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        okb.g(mk9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return jie.c.a(getClass()).b(this, (dae) obj);
    }

    public final f8e f() {
        return (f8e) d(5);
    }

    public final f8e g() {
        f8e f8eVar = (f8e) d(5);
        if (!f8eVar.a.equals(this)) {
            if (!f8eVar.b.m()) {
                dae daeVar = (dae) f8eVar.a.d(4);
                jie.c.a(daeVar.getClass()).zzg(daeVar, f8eVar.b);
                f8eVar.b = daeVar;
            }
            dae daeVar2 = f8eVar.b;
            jie.c.a(daeVar2.getClass()).zzg(daeVar2, this);
        }
        return f8eVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int c = jie.c.a(getClass()).c(this);
                this.zza = c;
                return c;
            }
            return i;
        }
        return jie.c.a(getClass()).c(this);
    }

    public final void j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void l() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean m() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ghe.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ghe.c(this, sb, 0);
        return sb.toString();
    }
}
