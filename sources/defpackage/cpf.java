package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class cpf extends qnf {
    private static final Map zzb = new ConcurrentHashMap();
    protected jrf zzc;
    private int zzd;

    public cpf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = jrf.e;
    }

    public static kpf b(kpf kpfVar) {
        int i;
        int size = kpfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return kpfVar.zzg(i);
    }

    public static Object c(Method method, cpf cpfVar, Object... objArr) {
        try {
            return method.invoke(cpfVar, objArr);
        } catch (IllegalAccessException e) {
            kic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    kic.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, cpf cpfVar) {
        cpfVar.d();
        zzb.put(cls, cpfVar);
    }

    public static cpf k(Class cls) {
        Map map = zzb;
        cpf cpfVar = (cpf) map.get(cls);
        if (cpfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                cpfVar = (cpf) map.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (cpfVar == null) {
            try {
                cpf cpfVar2 = (cpf) ((cpf) nrf.a.allocateInstance(cls)).h(6, null);
                if (cpfVar2 != null) {
                    map.put(cls, cpfVar2);
                    return cpfVar2;
                }
                qmb.c();
                return null;
            } catch (InstantiationException e2) {
                vka.k(e2);
                return null;
            }
        }
        return cpfVar;
    }

    @Override
    public final int a(arf arfVar) {
        if (g()) {
            int d = arfVar.d(this);
            if (d >= 0) {
                return d;
            }
            qmb.g(mm9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = arfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            qmb.g(mm9.j(d2, "serialized size must be non-negative, was "));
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
        return xqf.c.a(getClass()).b(this, (cpf) obj);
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

    public abstract Object h(int i, cpf cpfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = xqf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return xqf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = xqf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            qmb.g(mm9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = xqf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        qmb.g(mm9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final bpf j() {
        return (bpf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = lqf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lqf.c(this, sb, 0);
        return sb.toString();
    }
}
