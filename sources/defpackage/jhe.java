package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class jhe extends z6e {
    private static final Map zzb = new ConcurrentHashMap();
    protected ote zzc;
    private int zzd;

    public jhe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ote.f;
    }

    public static final boolean c(jhe jheVar, boolean z) {
        byte byteValue = ((Byte) jheVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = ppe.c.a(jheVar.getClass()).d(jheVar);
        if (z) {
            jheVar.d(2);
        }
        return d;
    }

    public static jhe h(Class cls) {
        Map map = zzb;
        jhe jheVar = (jhe) map.get(cls);
        if (jheVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                jheVar = (jhe) map.get(cls);
            } catch (ClassNotFoundException e) {
                tu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (jheVar == null) {
            try {
                jhe jheVar2 = (jhe) ((jhe) tue.a.allocateInstance(cls)).d(6);
                if (jheVar2 != null) {
                    map.put(cls, jheVar2);
                    return jheVar2;
                }
                irb.a();
                return null;
            } catch (InstantiationException e2) {
                gja.l(e2);
                return null;
            }
        }
        return jheVar;
    }

    public static Object i(Method method, jhe jheVar, Object... objArr) {
        try {
            return method.invoke(jheVar, objArr);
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

    public static void k(Class cls, jhe jheVar) {
        jheVar.j();
        zzb.put(cls, jheVar);
    }

    @Override
    public final int b(hqe hqeVar) {
        if (m()) {
            int e = hqeVar.e(this);
            if (e >= 0) {
                return e;
            }
            irb.b(ms9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int e2 = hqeVar.e(this);
            if (e2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
                return e2;
            }
            irb.b(ms9.j(e2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = ppe.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            irb.b(ms9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = ppe.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | e2;
            return e2;
        }
        irb.b(ms9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ppe.c.a(getClass()).b(this, (jhe) obj);
    }

    public final lfe f() {
        return (lfe) d(5);
    }

    public final lfe g() {
        lfe lfeVar = (lfe) d(5);
        if (!lfeVar.a.equals(this)) {
            if (!lfeVar.b.m()) {
                jhe jheVar = (jhe) lfeVar.a.d(4);
                ppe.c.a(jheVar.getClass()).zzg(jheVar, lfeVar.b);
                lfeVar.b = jheVar;
            }
            jhe jheVar2 = lfeVar.b;
            ppe.c.a(jheVar2.getClass()).zzg(jheVar2, this);
        }
        return lfeVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int c = ppe.c.a(getClass()).c(this);
                this.zza = c;
                return c;
            }
            return i;
        }
        return ppe.c.a(getClass()).c(this);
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
        char[] cArr = moe.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        moe.c(this, sb, 0);
        return sb.toString();
    }
}
