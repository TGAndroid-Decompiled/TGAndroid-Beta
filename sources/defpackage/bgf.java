package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class bgf extends e6f {
    private static Map<Object, bgf> zzd = new ConcurrentHashMap();
    protected dsf zzb;
    private int zzc;

    public bgf() {
        this.zza = 0;
        this.zzb = dsf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, bgf bgfVar, Object... objArr) {
        try {
            return method.invoke(bgfVar, objArr);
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

    public static bgf f(Class cls) {
        bgf bgfVar = zzd.get(cls);
        if (bgfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bgfVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                hv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bgfVar == null) {
            try {
                bgf bgfVar2 = (bgf) ((bgf) wsf.a.allocateInstance(cls)).d(6);
                if (bgfVar2 != null) {
                    zzd.put(cls, bgfVar2);
                    return bgfVar2;
                }
                w5c.e();
                return null;
            } catch (InstantiationException e2) {
                vga.q(e2);
                return null;
            }
        }
        return bgfVar;
    }

    public static void g(Class cls, bgf bgfVar) {
        zzd.put(cls, bgfVar);
    }

    public static nhf i() {
        return kgf.d;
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
        sof sofVar = sof.c;
        sofVar.getClass();
        return sofVar.a(getClass()).f(this, (bgf) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            sof sofVar = sof.c;
            sofVar.getClass();
            int zzb = sofVar.a(getClass()).zzb(this);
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
        sof sofVar = sof.c;
        sofVar.getClass();
        int g = sofVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        mde.c(this, sb, 0);
        return sb.toString();
    }
}
