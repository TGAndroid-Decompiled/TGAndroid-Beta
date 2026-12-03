package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class kde extends a3e {
    private static final Map zzb = new ConcurrentHashMap();
    protected ppe zzc;
    private int zzd;

    public kde() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ppe.f;
    }

    public static final boolean c(kde kdeVar, boolean z) {
        byte byteValue = ((Byte) kdeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = qle.c.a(kdeVar.getClass()).d(kdeVar);
        if (z) {
            kdeVar.d(2);
        }
        return d;
    }

    public static kde h(Class cls) {
        Map map = zzb;
        kde kdeVar = (kde) map.get(cls);
        if (kdeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                kdeVar = (kde) map.get(cls);
            } catch (ClassNotFoundException e) {
                yt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (kdeVar == null) {
            try {
                kde kdeVar2 = (kde) ((kde) uqe.a.allocateInstance(cls)).d(6);
                if (kdeVar2 != null) {
                    map.put(cls, kdeVar2);
                    return kdeVar2;
                }
                knb.c();
                return null;
            } catch (InstantiationException e2) {
                cqa.k(e2);
                return null;
            }
        }
        return kdeVar;
    }

    public static Object i(Method method, kde kdeVar, Object... objArr) {
        try {
            return method.invoke(kdeVar, objArr);
        } catch (IllegalAccessException e) {
            rkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    rkc.f("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, kde kdeVar) {
        kdeVar.j();
        zzb.put(cls, kdeVar);
    }

    @Override
    public final int b(ime imeVar) {
        if (m()) {
            int e = imeVar.e(this);
            if (e >= 0) {
                return e;
            }
            knb.g(ep9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = imeVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            knb.g(ep9.j(e2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = qle.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            knb.g(ep9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = qle.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        knb.g(ep9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return qle.c.a(getClass()).b(this, (kde) obj);
    }

    public final mbe f() {
        return (mbe) d(5);
    }

    public final mbe g() {
        mbe mbeVar = (mbe) d(5);
        if (!mbeVar.a.equals(this)) {
            if (!mbeVar.b.m()) {
                kde kdeVar = (kde) mbeVar.a.d(4);
                qle.c.a(kdeVar.getClass()).zzg(kdeVar, mbeVar.b);
                mbeVar.b = kdeVar;
            }
            kde kdeVar2 = mbeVar.b;
            qle.c.a(kdeVar2.getClass()).zzg(kdeVar2, this);
        }
        return mbeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int c = qle.c.a(getClass()).c(this);
                this.zza = c;
                return c;
            }
            return i;
        }
        return qle.c.a(getClass()).c(this);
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
        char[] cArr = nke.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        nke.c(this, sb, 0);
        return sb.toString();
    }
}
