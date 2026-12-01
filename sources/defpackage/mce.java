package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class mce extends b2e {
    private static final Map zzb = new ConcurrentHashMap();
    protected roe zzc;
    private int zzd;

    public mce() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = roe.f;
    }

    public static final boolean c(mce mceVar, boolean z) {
        byte byteValue = ((Byte) mceVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = ske.c.a(mceVar.getClass()).e(mceVar);
        if (z) {
            mceVar.d(2);
        }
        return e;
    }

    public static mce h(Class cls) {
        Map map = zzb;
        mce mceVar = (mce) map.get(cls);
        if (mceVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mceVar = (mce) map.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (mceVar == null) {
            try {
                mce mceVar2 = (mce) ((mce) wpe.a.allocateInstance(cls)).d(6);
                if (mceVar2 != null) {
                    map.put(cls, mceVar2);
                    return mceVar2;
                }
                rmb.c();
                return null;
            } catch (InstantiationException e2) {
                wka.k(e2);
                return null;
            }
        }
        return mceVar;
    }

    public static Object i(Method method, mce mceVar, Object... objArr) {
        try {
            return method.invoke(mceVar, objArr);
        } catch (IllegalAccessException e) {
            nic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nic.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, mce mceVar) {
        mceVar.j();
        zzb.put(cls, mceVar);
    }

    @Override
    public final int b(kle kleVar) {
        if (m()) {
            int f = kleVar.f(this);
            if (f >= 0) {
                return f;
            }
            rmb.g(nm9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = kleVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            rmb.g(nm9.j(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = ske.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            rmb.g(nm9.j(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = ske.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        rmb.g(nm9.j(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ske.c.a(getClass()).b(this, (mce) obj);
    }

    public final oae f() {
        return (oae) d(5);
    }

    public final oae g() {
        oae oaeVar = (oae) d(5);
        if (!oaeVar.a.equals(this)) {
            if (!oaeVar.b.m()) {
                mce mceVar = (mce) oaeVar.a.d(4);
                ske.c.a(mceVar.getClass()).zzg(mceVar, oaeVar.b);
                oaeVar.b = mceVar;
            }
            mce mceVar2 = oaeVar.b;
            ske.c.a(mceVar2.getClass()).zzg(mceVar2, this);
        }
        return oaeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int d = ske.c.a(getClass()).d(this);
                this.zza = d;
                return d;
            }
            return i;
        }
        return ske.c.a(getClass()).d(this);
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
        char[] cArr = pje.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        pje.c(this, sb, 0);
        return sb.toString();
    }
}
