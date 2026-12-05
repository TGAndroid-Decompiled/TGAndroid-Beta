package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class afe extends q4e {
    private static final Map zzb = new ConcurrentHashMap();
    protected fre zzc;
    private int zzd;

    public afe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = fre.f;
    }

    public static final boolean c(afe afeVar, boolean z) {
        byte byteValue = ((Byte) afeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = fne.c.a(afeVar.getClass()).d(afeVar);
        if (z) {
            afeVar.d(2);
        }
        return d;
    }

    public static afe h(Class cls) {
        Map map = zzb;
        afe afeVar = (afe) map.get(cls);
        if (afeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                afeVar = (afe) map.get(cls);
            } catch (ClassNotFoundException e) {
                zt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (afeVar == null) {
            try {
                afe afeVar2 = (afe) ((afe) kse.a.allocateInstance(cls)).d(6);
                if (afeVar2 != null) {
                    map.put(cls, afeVar2);
                    return afeVar2;
                }
                xob.b();
                return null;
            } catch (InstantiationException e2) {
                rla.l(e2);
                return null;
            }
        }
        return afeVar;
    }

    public static Object i(Method method, afe afeVar, Object... objArr) {
        try {
            return method.invoke(afeVar, objArr);
        } catch (IllegalAccessException e) {
            ucc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    ucc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, afe afeVar) {
        afeVar.j();
        zzb.put(cls, afeVar);
    }

    @Override
    public final int b(xne xneVar) {
        if (m()) {
            int e = xneVar.e(this);
            if (e >= 0) {
                return e;
            }
            xob.c(io9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = xneVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            xob.c(io9.j(e2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = fne.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            xob.c(io9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = fne.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        xob.c(io9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return fne.c.a(getClass()).b(this, (afe) obj);
    }

    public final cde f() {
        return (cde) d(5);
    }

    public final cde g() {
        cde cdeVar = (cde) d(5);
        if (!cdeVar.a.equals(this)) {
            if (!cdeVar.b.m()) {
                afe afeVar = (afe) cdeVar.a.d(4);
                fne.c.a(afeVar.getClass()).zzg(afeVar, cdeVar.b);
                cdeVar.b = afeVar;
            }
            afe afeVar2 = cdeVar.b;
            fne.c.a(afeVar2.getClass()).zzg(afeVar2, this);
        }
        return cdeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int c = fne.c.a(getClass()).c(this);
                this.zza = c;
                return c;
            }
            return i;
        }
        return fne.c.a(getClass()).c(this);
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
        char[] cArr = cme.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        cme.c(this, sb, 0);
        return sb.toString();
    }
}
