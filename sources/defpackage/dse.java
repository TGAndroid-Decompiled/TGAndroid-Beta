package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class dse extends she {
    private static final Map zzb = new ConcurrentHashMap();
    protected j4f zzc;
    private int zzd;

    public dse() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = j4f.f;
    }

    public static final boolean c(dse dseVar, boolean z) {
        byte byteValue = ((Byte) dseVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = j0f.c.a(dseVar.getClass()).d(dseVar);
        if (z) {
            dseVar.d(2);
        }
        return d;
    }

    public static dse h(Class cls) {
        Map map = zzb;
        dse dseVar = (dse) map.get(cls);
        if (dseVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dseVar = (dse) map.get(cls);
            } catch (ClassNotFoundException e) {
                au3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dseVar == null) {
            try {
                dse dseVar2 = (dse) ((dse) o5f.a.allocateInstance(cls)).d(6);
                if (dseVar2 != null) {
                    map.put(cls, dseVar2);
                    return dseVar2;
                }
                wzb.a();
                return null;
            } catch (InstantiationException e2) {
                ffa.o(e2);
                return null;
            }
        }
        return dseVar;
    }

    public static Object i(Method method, dse dseVar, Object... objArr) {
        try {
            return method.invoke(dseVar, objArr);
        } catch (IllegalAccessException e) {
            nhc.k("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nhc.k("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, dse dseVar) {
        dseVar.j();
        zzb.put(cls, dseVar);
    }

    @Override
    public final int b(b1f b1fVar) {
        if (m()) {
            int e = b1fVar.e(this);
            if (e >= 0) {
                return e;
            }
            wzb.b(le9.l(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = b1fVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            wzb.b(le9.l(e2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = j0f.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            wzb.b(le9.l(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = j0f.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        wzb.b(le9.l(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return j0f.c.a(getClass()).b(this, (dse) obj);
    }

    public final fqe f() {
        return (fqe) d(5);
    }

    public final fqe g() {
        fqe fqeVar = (fqe) d(5);
        if (!fqeVar.a.equals(this)) {
            if (!fqeVar.b.m()) {
                dse dseVar = (dse) fqeVar.a.d(4);
                j0f.c.a(dseVar.getClass()).zzg(dseVar, fqeVar.b);
                fqeVar.b = dseVar;
            }
            dse dseVar2 = fqeVar.b;
            j0f.c.a(dseVar2.getClass()).zzg(dseVar2, this);
        }
        return fqeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int c = j0f.c.a(getClass()).c(this);
                this.zza = c;
                return c;
            }
            return i;
        }
        return j0f.c.a(getClass()).c(this);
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
        char[] cArr = gze.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        gze.c(this, sb, 0);
        return sb.toString();
    }
}
