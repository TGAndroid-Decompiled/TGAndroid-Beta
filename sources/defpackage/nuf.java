package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class nuf extends btf {
    private static final Map zzb = new ConcurrentHashMap();
    protected uwf zzc;
    private int zzd;

    public nuf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = uwf.e;
    }

    public static vuf b(vuf vufVar) {
        int i;
        int size = vufVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return vufVar.zzg(i);
    }

    public static Object c(Method method, nuf nufVar, Object... objArr) {
        try {
            return method.invoke(nufVar, objArr);
        } catch (IllegalAccessException e) {
            pfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    pfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, nuf nufVar) {
        nufVar.d();
        zzb.put(cls, nufVar);
    }

    public static nuf k(Class cls) {
        Map map = zzb;
        nuf nufVar = (nuf) map.get(cls);
        if (nufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                nufVar = (nuf) map.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (nufVar == null) {
            try {
                nuf nufVar2 = (nuf) ((nuf) ywf.a.allocateInstance(cls)).h(6, null);
                if (nufVar2 != null) {
                    map.put(cls, nufVar2);
                    return nufVar2;
                }
                trb.a();
                return null;
            } catch (InstantiationException e2) {
                kja.l(e2);
                return null;
            }
        }
        return nufVar;
    }

    @Override
    public final int a(lwf lwfVar) {
        if (g()) {
            int d = lwfVar.d(this);
            if (d >= 0) {
                return d;
            }
            trb.b(qs9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = lwfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            trb.b(qs9.j(d2, "serialized size must be non-negative, was "));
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
        return iwf.c.a(getClass()).b(this, (nuf) obj);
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

    public abstract Object h(int i, nuf nufVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = iwf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return iwf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = iwf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            trb.b(qs9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = iwf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        trb.b(qs9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final muf j() {
        return (muf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = wvf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        wvf.c(this, sb, 0);
        return sb.toString();
    }
}
