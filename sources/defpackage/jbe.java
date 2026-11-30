package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class jbe extends y0e {
    private static final Map zzb = new ConcurrentHashMap();
    protected one zzc;
    private int zzd;

    public jbe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = one.f;
    }

    public static final boolean c(jbe jbeVar, boolean z) {
        byte byteValue = ((Byte) jbeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = pje.c.a(jbeVar.getClass()).d(jbeVar);
        if (z) {
            jbeVar.d(2);
        }
        return d;
    }

    public static jbe h(Class cls) {
        Map map = zzb;
        jbe jbeVar = (jbe) map.get(cls);
        if (jbeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                jbeVar = (jbe) map.get(cls);
            } catch (ClassNotFoundException e) {
                js3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (jbeVar == null) {
            try {
                jbe jbeVar2 = (jbe) ((jbe) toe.a.allocateInstance(cls)).d(6);
                if (jbeVar2 != null) {
                    map.put(cls, jbeVar2);
                    return jbeVar2;
                }
                llb.c();
                return null;
            } catch (InstantiationException e2) {
                qja.k(e2);
                return null;
            }
        }
        return jbeVar;
    }

    public static Object i(Method method, jbe jbeVar, Object... objArr) {
        try {
            return method.invoke(jbeVar, objArr);
        } catch (IllegalAccessException e) {
            fhc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    fhc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, jbe jbeVar) {
        jbeVar.j();
        zzb.put(cls, jbeVar);
    }

    @Override
    public final int b(hke hkeVar) {
        if (m()) {
            int f = hkeVar.f(this);
            if (f >= 0) {
                return f;
            }
            llb.g(jl9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = hkeVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            llb.g(jl9.j(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = pje.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            llb.g(jl9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = pje.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        llb.g(jl9.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return pje.c.a(getClass()).b(this, (jbe) obj);
    }

    public final l9e f() {
        return (l9e) d(5);
    }

    public final l9e g() {
        l9e l9eVar = (l9e) d(5);
        if (!l9eVar.a.equals(this)) {
            if (!l9eVar.b.m()) {
                jbe jbeVar = (jbe) l9eVar.a.d(4);
                pje.c.a(jbeVar.getClass()).zzg(jbeVar, l9eVar.b);
                l9eVar.b = jbeVar;
            }
            jbe jbeVar2 = l9eVar.b;
            pje.c.a(jbeVar2.getClass()).zzg(jbeVar2, this);
        }
        return l9eVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int c = pje.c.a(getClass()).c(this);
                this.zza = c;
                return c;
            }
            return i;
        }
        return pje.c.a(getClass()).c(this);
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
        char[] cArr = mie.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        mie.c(this, sb, 0);
        return sb.toString();
    }
}
