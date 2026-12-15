package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class buf extends psf {
    private static final Map zzb = new ConcurrentHashMap();
    protected iwf zzc;
    private int zzd;

    public buf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = iwf.e;
    }

    public static juf b(juf jufVar) {
        int i;
        int size = jufVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return jufVar.zzg(i);
    }

    public static Object c(Method method, buf bufVar, Object... objArr) {
        try {
            return method.invoke(bufVar, objArr);
        } catch (IllegalAccessException e) {
            gfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    gfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, buf bufVar) {
        bufVar.d();
        zzb.put(cls, bufVar);
    }

    public static buf k(Class cls) {
        Map map = zzb;
        buf bufVar = (buf) map.get(cls);
        if (bufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bufVar = (buf) map.get(cls);
            } catch (ClassNotFoundException e) {
                tu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bufVar == null) {
            try {
                buf bufVar2 = (buf) ((buf) mwf.a.allocateInstance(cls)).h(6, null);
                if (bufVar2 != null) {
                    map.put(cls, bufVar2);
                    return bufVar2;
                }
                irb.a();
                return null;
            } catch (InstantiationException e2) {
                gja.l(e2);
                return null;
            }
        }
        return bufVar;
    }

    @Override
    public final int a(zvf zvfVar) {
        if (g()) {
            int d = zvfVar.d(this);
            if (d >= 0) {
                return d;
            }
            irb.b(ms9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = zvfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            irb.b(ms9.j(d2, "serialized size must be non-negative, was "));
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
        return wvf.c.a(getClass()).b(this, (buf) obj);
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

    public abstract Object h(int i, buf bufVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = wvf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return wvf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = wvf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            irb.b(ms9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = wvf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        irb.b(ms9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final auf j() {
        return (auf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = kvf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        kvf.c(this, sb, 0);
        return sb.toString();
    }
}
