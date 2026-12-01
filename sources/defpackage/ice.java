package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class ice extends x1e {
    private static final Map zzb = new ConcurrentHashMap();
    protected noe zzc;
    private int zzd;

    public ice() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = noe.f;
    }

    public static final boolean c(ice iceVar, boolean z) {
        byte byteValue = ((Byte) iceVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = oke.c.a(iceVar.getClass()).e(iceVar);
        if (z) {
            iceVar.d(2);
        }
        return e;
    }

    public static ice h(Class cls) {
        Map map = zzb;
        ice iceVar = (ice) map.get(cls);
        if (iceVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                iceVar = (ice) map.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (iceVar == null) {
            try {
                ice iceVar2 = (ice) ((ice) spe.a.allocateInstance(cls)).d(6);
                if (iceVar2 != null) {
                    map.put(cls, iceVar2);
                    return iceVar2;
                }
                nmb.c();
                return null;
            } catch (InstantiationException e2) {
                ska.k(e2);
                return null;
            }
        }
        return iceVar;
    }

    public static Object i(Method method, ice iceVar, Object... objArr) {
        try {
            return method.invoke(iceVar, objArr);
        } catch (IllegalAccessException e) {
            hic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    hic.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, ice iceVar) {
        iceVar.j();
        zzb.put(cls, iceVar);
    }

    @Override
    public final int b(gle gleVar) {
        if (m()) {
            int f = gleVar.f(this);
            if (f >= 0) {
                return f;
            }
            nmb.g(jm9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = gleVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            nmb.g(jm9.j(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = oke.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            nmb.g(jm9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = oke.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        nmb.g(jm9.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return oke.c.a(getClass()).b(this, (ice) obj);
    }

    public final kae f() {
        return (kae) d(5);
    }

    public final kae g() {
        kae kaeVar = (kae) d(5);
        if (!kaeVar.a.equals(this)) {
            if (!kaeVar.b.m()) {
                ice iceVar = (ice) kaeVar.a.d(4);
                oke.c.a(iceVar.getClass()).zzg(iceVar, kaeVar.b);
                kaeVar.b = iceVar;
            }
            ice iceVar2 = kaeVar.b;
            oke.c.a(iceVar2.getClass()).zzg(iceVar2, this);
        }
        return kaeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int d = oke.c.a(getClass()).d(this);
                this.zza = d;
                return d;
            }
            return i;
        }
        return oke.c.a(getClass()).d(this);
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
        char[] cArr = lje.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lje.c(this, sb, 0);
        return sb.toString();
    }
}
