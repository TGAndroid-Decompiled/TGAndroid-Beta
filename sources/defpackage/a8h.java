package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class a8h extends qxg {
    private static final Map zzb = new ConcurrentHashMap();
    protected dkh zzc;
    private int zzd;

    public a8h() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = dkh.f;
    }

    public static final boolean c(a8h a8hVar, boolean z) {
        byte byteValue = ((Byte) a8hVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = egh.c.a(a8hVar.getClass()).e(a8hVar);
        if (z) {
            a8hVar.d(2);
        }
        return e;
    }

    public static a8h h(Class cls) {
        Map map = zzb;
        a8h a8hVar = (a8h) map.get(cls);
        if (a8hVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                a8hVar = (a8h) map.get(cls);
            } catch (ClassNotFoundException e) {
                bs3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (a8hVar == null) {
            try {
                a8h a8hVar2 = (a8h) ((a8h) ilh.a.allocateInstance(cls)).d(6);
                if (a8hVar2 != null) {
                    map.put(cls, a8hVar2);
                    return a8hVar2;
                }
                rfe.a();
                return null;
            } catch (InstantiationException e2) {
                xha.p(e2);
                return null;
            }
        }
        return a8hVar;
    }

    public static Object i(Method method, a8h a8hVar, Object... objArr) {
        try {
            return method.invoke(a8hVar, objArr);
        } catch (IllegalAccessException e) {
            cze.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    cze.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, a8h a8hVar) {
        a8hVar.j();
        zzb.put(cls, a8hVar);
    }

    @Override
    public final int b(wgh wghVar) {
        if (m()) {
            int f = wghVar.f(this);
            if (f >= 0) {
                return f;
            }
            rfe.b(mob.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = wghVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            rfe.b(mob.j(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = egh.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            rfe.b(mob.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = egh.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        rfe.b(mob.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return egh.c.a(getClass()).c(this, (a8h) obj);
    }

    public final c6h f() {
        return (c6h) d(5);
    }

    public final c6h g() {
        c6h c6hVar = (c6h) d(5);
        if (!c6hVar.a.equals(this)) {
            if (!c6hVar.b.m()) {
                a8h a8hVar = (a8h) c6hVar.a.d(4);
                egh.c.a(a8hVar.getClass()).zzg(a8hVar, c6hVar.b);
                c6hVar.b = a8hVar;
            }
            a8h a8hVar2 = c6hVar.b;
            egh.c.a(a8hVar2.getClass()).zzg(a8hVar2, this);
        }
        return c6hVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int d = egh.c.a(getClass()).d(this);
                this.zza = d;
                return d;
            }
            return i;
        }
        return egh.c.a(getClass()).d(this);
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
        char[] cArr = cfh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        cfh.c(this, sb, 0);
        return sb.toString();
    }
}
