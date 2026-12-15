package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class luf extends zsf {
    private static final Map zzb = new ConcurrentHashMap();
    protected swf zzc;
    private int zzd;

    public luf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = swf.e;
    }

    public static tuf b(tuf tufVar) {
        int i;
        int size = tufVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return tufVar.zzg(i);
    }

    public static Object c(Method method, luf lufVar, Object... objArr) {
        try {
            return method.invoke(lufVar, objArr);
        } catch (IllegalAccessException e) {
            nfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, luf lufVar) {
        lufVar.d();
        zzb.put(cls, lufVar);
    }

    public static luf k(Class cls) {
        Map map = zzb;
        luf lufVar = (luf) map.get(cls);
        if (lufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lufVar = (luf) map.get(cls);
            } catch (ClassNotFoundException e) {
                vu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (lufVar == null) {
            try {
                luf lufVar2 = (luf) ((luf) wwf.a.allocateInstance(cls)).h(6, null);
                if (lufVar2 != null) {
                    map.put(cls, lufVar2);
                    return lufVar2;
                }
                prb.a();
                return null;
            } catch (InstantiationException e2) {
                jja.l(e2);
                return null;
            }
        }
        return lufVar;
    }

    @Override
    public final int a(jwf jwfVar) {
        if (g()) {
            int d = jwfVar.d(this);
            if (d >= 0) {
                return d;
            }
            prb.b(ps9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = jwfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            prb.b(ps9.j(d2, "serialized size must be non-negative, was "));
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
        return gwf.c.a(getClass()).b(this, (luf) obj);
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

    public abstract Object h(int i, luf lufVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = gwf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return gwf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = gwf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            prb.b(ps9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = gwf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        prb.b(ps9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final kuf j() {
        return (kuf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = uvf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        uvf.c(this, sb, 0);
        return sb.toString();
    }
}
