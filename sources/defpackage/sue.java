package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class sue extends ike {
    private static final Map zzb = new ConcurrentHashMap();
    protected w6f zzc;
    private int zzd;

    public sue() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = w6f.f;
    }

    public static final boolean c(sue sueVar, boolean z) {
        byte byteValue = ((Byte) sueVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = x2f.c.a(sueVar.getClass()).e(sueVar);
        if (z) {
            sueVar.d(2);
        }
        return e;
    }

    public static sue h(Class cls) {
        Map map = zzb;
        sue sueVar = (sue) map.get(cls);
        if (sueVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                sueVar = (sue) map.get(cls);
            } catch (ClassNotFoundException e) {
                hv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (sueVar == null) {
            try {
                sue sueVar2 = (sue) ((sue) b8f.a.allocateInstance(cls)).d(6);
                if (sueVar2 != null) {
                    map.put(cls, sueVar2);
                    return sueVar2;
                }
                w5c.e();
                return null;
            } catch (InstantiationException e2) {
                vga.q(e2);
                return null;
            }
        }
        return sueVar;
    }

    public static Object i(Method method, sue sueVar, Object... objArr) {
        try {
            return method.invoke(sueVar, objArr);
        } catch (IllegalAccessException e) {
            w5c.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    w5c.i("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, sue sueVar) {
        sueVar.j();
        zzb.put(cls, sueVar);
    }

    @Override
    public final int b(p3f p3fVar) {
        if (m()) {
            int f = p3fVar.f(this);
            if (f >= 0) {
                return f;
            }
            w5c.h(dg9.m(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = p3fVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            w5c.h(dg9.m(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = x2f.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            w5c.h(dg9.m(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = x2f.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        w5c.h(dg9.m(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return x2f.c.a(getClass()).c(this, (sue) obj);
    }

    public final use f() {
        return (use) d(5);
    }

    public final use g() {
        use useVar = (use) d(5);
        if (!useVar.a.equals(this)) {
            if (!useVar.b.m()) {
                sue sueVar = (sue) useVar.a.d(4);
                x2f.c.a(sueVar.getClass()).zzg(sueVar, useVar.b);
                useVar.b = sueVar;
            }
            sue sueVar2 = useVar.b;
            x2f.c.a(sueVar2.getClass()).zzg(sueVar2, this);
        }
        return useVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int d = x2f.c.a(getClass()).d(this);
                this.zza = d;
                return d;
            }
            return i;
        }
        return x2f.c.a(getClass()).d(this);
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
        char[] cArr = u1f.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        u1f.c(this, sb, 0);
        return sb.toString();
    }
}
