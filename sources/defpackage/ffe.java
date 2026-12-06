package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class ffe extends v4e {
    private static final Map zzb = new ConcurrentHashMap();
    protected kre zzc;
    private int zzd;

    public ffe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = kre.f;
    }

    public static final boolean c(ffe ffeVar, boolean z) {
        byte byteValue = ((Byte) ffeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = lne.c.a(ffeVar.getClass()).d(ffeVar);
        if (z) {
            ffeVar.d(2);
        }
        return d;
    }

    public static ffe h(Class cls) {
        Map map = zzb;
        ffe ffeVar = (ffe) map.get(cls);
        if (ffeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ffeVar = (ffe) map.get(cls);
            } catch (ClassNotFoundException e) {
                du3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ffeVar == null) {
            try {
                ffe ffeVar2 = (ffe) ((ffe) pse.a.allocateInstance(cls)).d(6);
                if (ffeVar2 != null) {
                    map.put(cls, ffeVar2);
                    return ffeVar2;
                }
                fpb.b();
                return null;
            } catch (InstantiationException e2) {
                dma.k(e2);
                return null;
            }
        }
        return ffeVar;
    }

    public static Object i(Method method, ffe ffeVar, Object... objArr) {
        try {
            return method.invoke(ffeVar, objArr);
        } catch (IllegalAccessException e) {
            lec.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    lec.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, ffe ffeVar) {
        ffeVar.j();
        zzb.put(cls, ffeVar);
    }

    @Override
    public final int b(doe doeVar) {
        if (m()) {
            int e = doeVar.e(this);
            if (e >= 0) {
                return e;
            }
            fpb.c(to9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = doeVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            fpb.c(to9.k(e2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = lne.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            fpb.c(to9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = lne.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        fpb.c(to9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return lne.c.a(getClass()).b(this, (ffe) obj);
    }

    public final hde f() {
        return (hde) d(5);
    }

    public final hde g() {
        hde hdeVar = (hde) d(5);
        if (!hdeVar.a.equals(this)) {
            if (!hdeVar.b.m()) {
                ffe ffeVar = (ffe) hdeVar.a.d(4);
                lne.c.a(ffeVar.getClass()).zzg(ffeVar, hdeVar.b);
                hdeVar.b = ffeVar;
            }
            ffe ffeVar2 = hdeVar.b;
            lne.c.a(ffeVar2.getClass()).zzg(ffeVar2, this);
        }
        return hdeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int c = lne.c.a(getClass()).c(this);
                this.zza = c;
                return c;
            }
            return i;
        }
        return lne.c.a(getClass()).c(this);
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
        char[] cArr = ime.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ime.c(this, sb, 0);
        return sb.toString();
    }
}
