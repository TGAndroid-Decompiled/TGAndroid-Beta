package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class oph extends rfh {
    private static Map<Object, oph> zzd = new ConcurrentHashMap();
    protected r1i zzb;
    private int zzc;

    public oph() {
        this.zza = 0;
        this.zzb = r1i.f;
        this.zzc = -1;
    }

    public static Object e(Method method, oph ophVar, Object... objArr) {
        try {
            return method.invoke(ophVar, objArr);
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

    public static oph f(Class cls) {
        oph ophVar = zzd.get(cls);
        if (ophVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ophVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                as3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ophVar == null) {
            try {
                oph ophVar2 = (oph) ((oph) k2i.a.allocateInstance(cls)).d(6);
                if (ophVar2 != null) {
                    zzd.put(cls, ophVar2);
                    return ophVar2;
                }
                vce.a();
                return null;
            } catch (InstantiationException e2) {
                t6a.q(e2);
                return null;
            }
        }
        return ophVar;
    }

    public static void g(Class cls, oph ophVar) {
        zzd.put(cls, ophVar);
    }

    public static brh i() {
        return xph.d;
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
        gyh gyhVar = gyh.c;
        gyhVar.getClass();
        return gyhVar.a(getClass()).f(this, (oph) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            gyh gyhVar = gyh.c;
            gyhVar.getClass();
            int zzb = gyhVar.a(getClass()).zzb(this);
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
        gyh gyhVar = gyh.c;
        gyhVar.getClass();
        int g = gyhVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lng.c(this, sb, 0);
        return sb.toString();
    }
}
