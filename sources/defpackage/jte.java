package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class jte extends zie {
    private static final Map zzb = new ConcurrentHashMap();
    protected n5f zzc;
    private int zzd;

    public jte() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = n5f.f;
    }

    public static final boolean c(jte jteVar, boolean z) {
        byte byteValue = ((Byte) jteVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = o1f.c.a(jteVar.getClass()).e(jteVar);
        if (z) {
            jteVar.d(2);
        }
        return e;
    }

    public static jte h(Class cls) {
        Map map = zzb;
        jte jteVar = (jte) map.get(cls);
        if (jteVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                jteVar = (jte) map.get(cls);
            } catch (ClassNotFoundException e) {
                fv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (jteVar == null) {
            try {
                jte jteVar2 = (jte) ((jte) s6f.a.allocateInstance(cls)).d(6);
                if (jteVar2 != null) {
                    map.put(cls, jteVar2);
                    return jteVar2;
                }
                qac.e();
                return null;
            } catch (InstantiationException e2) {
                wfa.q(e2);
                return null;
            }
        }
        return jteVar;
    }

    public static Object i(Method method, jte jteVar, Object... objArr) {
        try {
            return method.invoke(jteVar, objArr);
        } catch (IllegalAccessException e) {
            qac.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    qac.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, jte jteVar) {
        jteVar.j();
        zzb.put(cls, jteVar);
    }

    @Override
    public final int b(g2f g2fVar) {
        if (m()) {
            int f = g2fVar.f(this);
            if (f >= 0) {
                return f;
            }
            qac.g(bxb.i(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = g2fVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            qac.g(bxb.i(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = o1f.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            qac.g(bxb.i(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = o1f.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        qac.g(bxb.i(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return o1f.c.a(getClass()).c(this, (jte) obj);
    }

    public final lre f() {
        return (lre) d(5);
    }

    public final lre g() {
        lre lreVar = (lre) d(5);
        if (!lreVar.a.equals(this)) {
            if (!lreVar.b.m()) {
                jte jteVar = (jte) lreVar.a.d(4);
                o1f.c.a(jteVar.getClass()).zzg(jteVar, lreVar.b);
                lreVar.b = jteVar;
            }
            jte jteVar2 = lreVar.b;
            o1f.c.a(jteVar2.getClass()).zzg(jteVar2, this);
        }
        return lreVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int d = o1f.c.a(getClass()).d(this);
                this.zza = d;
                return d;
            }
            return i;
        }
        return o1f.c.a(getClass()).d(this);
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
        char[] cArr = l0f.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        l0f.c(this, sb, 0);
        return sb.toString();
    }
}
