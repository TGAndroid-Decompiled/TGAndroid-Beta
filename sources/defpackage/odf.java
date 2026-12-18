package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class odf extends r3f {
    private static Map<Object, odf> zzd = new ConcurrentHashMap();
    protected qpf zzb;
    private int zzc;

    public odf() {
        this.zza = 0;
        this.zzb = qpf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, odf odfVar, Object... objArr) {
        try {
            return method.invoke(odfVar, objArr);
        } catch (IllegalAccessException e) {
            nhc.k("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nhc.k("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static odf f(Class cls) {
        odf odfVar = zzd.get(cls);
        if (odfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                odfVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                au3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (odfVar == null) {
            try {
                odf odfVar2 = (odf) ((odf) jqf.a.allocateInstance(cls)).d(6);
                if (odfVar2 != null) {
                    zzd.put(cls, odfVar2);
                    return odfVar2;
                }
                wzb.a();
                return null;
            } catch (InstantiationException e2) {
                ffa.o(e2);
                return null;
            }
        }
        return odfVar;
    }

    public static void g(Class cls, odf odfVar) {
        zzd.put(cls, odfVar);
    }

    public static aff i() {
        return xdf.d;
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
        fmf fmfVar = fmf.c;
        fmfVar.getClass();
        return fmfVar.a(getClass()).f(this, (odf) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            fmf fmfVar = fmf.c;
            fmfVar.getClass();
            int zzb = fmfVar.a(getClass()).zzb(this);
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
        fmf fmfVar = fmf.c;
        fmfVar.getClass();
        int g = fmfVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        wae.c(this, sb, 0);
        return sb.toString();
    }
}
