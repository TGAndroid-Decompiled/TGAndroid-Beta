package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class vgi extends jfi {
    private static final Map zzb = new ConcurrentHashMap();
    protected cji zzc;
    private int zzd;

    public vgi() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = cji.e;
    }

    public static dhi b(dhi dhiVar) {
        int i;
        int size = dhiVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return dhiVar.zzg(i);
    }

    public static Object c(Method method, vgi vgiVar, Object... objArr) {
        try {
            return method.invoke(vgiVar, objArr);
        } catch (IllegalAccessException e) {
            wte.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    wte.i("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, vgi vgiVar) {
        vgiVar.d();
        zzb.put(cls, vgiVar);
    }

    public static vgi k(Class cls) {
        Map map = zzb;
        vgi vgiVar = (vgi) map.get(cls);
        if (vgiVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vgiVar = (vgi) map.get(cls);
            } catch (ClassNotFoundException e) {
                as3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (vgiVar == null) {
            try {
                vgi vgiVar2 = (vgi) ((vgi) gji.a.allocateInstance(cls)).h(6, null);
                if (vgiVar2 != null) {
                    map.put(cls, vgiVar2);
                    return vgiVar2;
                }
                vce.a();
                return null;
            } catch (InstantiationException e2) {
                t6a.q(e2);
                return null;
            }
        }
        return vgiVar;
    }

    @Override
    public final int a(tii tiiVar) {
        if (g()) {
            int e = tiiVar.e(this);
            if (e >= 0) {
                return e;
            }
            vce.b(emb.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = tiiVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            vce.b(emb.j(e2, "serialized size must be non-negative, was "));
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
        return qii.c.a(getClass()).b(this, (vgi) obj);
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

    public abstract Object h(int i, vgi vgiVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int f = qii.c.a(getClass()).f(this);
                this.zza = f;
                return f;
            }
            return i;
        }
        return qii.c.a(getClass()).f(this);
    }

    public final int i() {
        if (g()) {
            int e = qii.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            vce.b(emb.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = qii.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        vce.b(emb.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final ugi j() {
        return (ugi) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = eii.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        eii.c(this, sb, 0);
        return sb.toString();
    }
}
