package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class gle extends vae {
    private static final Map zzb = new ConcurrentHashMap();
    protected kxe zzc;
    private int zzd;

    public gle() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = kxe.f;
    }

    public static final boolean c(gle gleVar, boolean z) {
        byte byteValue = ((Byte) gleVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = lte.c.a(gleVar.getClass()).e(gleVar);
        if (z) {
            gleVar.d(2);
        }
        return e;
    }

    public static gle h(Class cls) {
        Map map = zzb;
        gle gleVar = (gle) map.get(cls);
        if (gleVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                gleVar = (gle) map.get(cls);
            } catch (ClassNotFoundException e) {
                xu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (gleVar == null) {
            try {
                gle gleVar2 = (gle) ((gle) pye.a.allocateInstance(cls)).d(6);
                if (gleVar2 != null) {
                    map.put(cls, gleVar2);
                    return gleVar2;
                }
                cub.a();
                return null;
            } catch (InstantiationException e2) {
                ila.m(e2);
                return null;
            }
        }
        return gleVar;
    }

    public static Object i(Method method, gle gleVar, Object... objArr) {
        try {
            return method.invoke(gleVar, objArr);
        } catch (IllegalAccessException e) {
            xhc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    xhc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, gle gleVar) {
        gleVar.j();
        zzb.put(cls, gleVar);
    }

    @Override
    public final int b(due dueVar) {
        if (m()) {
            int f = dueVar.f(this);
            if (f >= 0) {
                return f;
            }
            cub.b(nu9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = dueVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            cub.b(nu9.k(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = lte.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            cub.b(nu9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = lte.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        cub.b(nu9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return lte.c.a(getClass()).c(this, (gle) obj);
    }

    public final ije f() {
        return (ije) d(5);
    }

    public final ije g() {
        ije ijeVar = (ije) d(5);
        if (!ijeVar.a.equals(this)) {
            if (!ijeVar.b.m()) {
                gle gleVar = (gle) ijeVar.a.d(4);
                lte.c.a(gleVar.getClass()).zzg(gleVar, ijeVar.b);
                ijeVar.b = gleVar;
            }
            gle gleVar2 = ijeVar.b;
            lte.c.a(gleVar2.getClass()).zzg(gleVar2, this);
        }
        return ijeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int d = lte.c.a(getClass()).d(this);
                this.zza = d;
                return d;
            }
            return i;
        }
        return lte.c.a(getClass()).d(this);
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
        char[] cArr = ise.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ise.c(this, sb, 0);
        return sb.toString();
    }
}
