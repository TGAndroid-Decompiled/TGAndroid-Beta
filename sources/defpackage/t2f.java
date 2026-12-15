package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class t2f extends wse {
    private static Map<Object, t2f> zzd = new ConcurrentHashMap();
    protected wef zzb;
    private int zzc;

    public t2f() {
        this.zza = 0;
        this.zzb = wef.f;
        this.zzc = -1;
    }

    public static Object e(Method method, t2f t2fVar, Object... objArr) {
        try {
            return method.invoke(t2fVar, objArr);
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

    public static t2f f(Class cls) {
        t2f t2fVar = zzd.get(cls);
        if (t2fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t2fVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                tu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (t2fVar == null) {
            try {
                t2f t2fVar2 = (t2f) ((t2f) pff.a.allocateInstance(cls)).d(6);
                if (t2fVar2 != null) {
                    zzd.put(cls, t2fVar2);
                    return t2fVar2;
                }
                irb.a();
                return null;
            } catch (InstantiationException e2) {
                gja.l(e2);
                return null;
            }
        }
        return t2fVar;
    }

    public static void g(Class cls, t2f t2fVar) {
        zzd.put(cls, t2fVar);
    }

    public static f4f i() {
        return c3f.d;
    }

    @Override
    public final void b(int i) {
        this.zzc = i;
    }

    @Override
    public final int c() {
        return this.zzc;
    }

    public abstract Object d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        lbf lbfVar = lbf.c;
        lbfVar.getClass();
        return lbfVar.a(getClass()).f(this, (t2f) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            lbf lbfVar = lbf.c;
            lbfVar.getClass();
            int zzb = lbfVar.a(getClass()).zzb(this);
            this.zzc = zzb;
            return zzb;
        }
        return i;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        lbf lbfVar = lbf.c;
        lbfVar.getClass();
        int g = lbfVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        yzd.c(this, sb, 0);
        return sb.toString();
    }
}
