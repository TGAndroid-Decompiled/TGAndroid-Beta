package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class h7g extends v5g {
    private static final Map zzb = new ConcurrentHashMap();
    protected o9g zzc;
    private int zzd;

    public h7g() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = o9g.e;
    }

    public static p7g b(p7g p7gVar) {
        int i;
        int size = p7gVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return p7gVar.zzg(i);
    }

    public static Object c(Method method, h7g h7gVar, Object... objArr) {
        try {
            return method.invoke(h7gVar, objArr);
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

    public static void e(Class cls, h7g h7gVar) {
        h7gVar.d();
        zzb.put(cls, h7gVar);
    }

    public static h7g k(Class cls) {
        Map map = zzb;
        h7g h7gVar = (h7g) map.get(cls);
        if (h7gVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                h7gVar = (h7g) map.get(cls);
            } catch (ClassNotFoundException e) {
                hv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (h7gVar == null) {
            try {
                h7g h7gVar2 = (h7g) ((h7g) s9g.a.allocateInstance(cls)).h(6, null);
                if (h7gVar2 != null) {
                    map.put(cls, h7gVar2);
                    return h7gVar2;
                }
                w5c.e();
                return null;
            } catch (InstantiationException e2) {
                vga.q(e2);
                return null;
            }
        }
        return h7gVar;
    }

    @Override
    public final int a(f9g f9gVar) {
        if (g()) {
            int d = f9gVar.d(this);
            if (d >= 0) {
                return d;
            }
            w5c.h(dg9.m(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = f9gVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            w5c.h(dg9.m(d2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public final void d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return c9g.c.a(getClass()).b(this, (h7g) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean g() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public abstract Object h(int i, h7g h7gVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = c9g.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return c9g.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = c9g.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            w5c.h(dg9.m(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = c9g.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        w5c.h(dg9.m(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final g7g j() {
        return (g7g) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = q8g.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        q8g.c(this, sb, 0);
        return sb.toString();
    }
}
