package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
public abstract class az4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, az4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected akc unknownFields;

    public az4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = akc.f;
    }

    public static az4 d(Class cls) {
        az4 az4Var = defaultInstanceMap.get(cls);
        if (az4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                az4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (az4Var == null) {
            try {
                az4 az4Var2 = (az4) ((az4) lkc.a.allocateInstance(cls)).c(6);
                if (az4Var2 != null) {
                    defaultInstanceMap.put(cls, az4Var2);
                    return az4Var2;
                }
                trb.a();
                return null;
            } catch (InstantiationException e2) {
                kja.l(e2);
                return null;
            }
        }
        return az4Var;
    }

    public static Object e(Method method, az4 az4Var, Object... objArr) {
        try {
            return method.invoke(az4Var, objArr);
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

    public static final boolean f(az4 az4Var, boolean z) {
        byte byteValue = ((Byte) az4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        u59 u59Var = u59.c;
        u59Var.getClass();
        boolean d = u59Var.a(az4Var.getClass()).d(az4Var);
        if (z) {
            az4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, az4 az4Var) {
        az4Var.h();
        defaultInstanceMap.put(cls, az4Var);
    }

    @Override
    public final int a(d3a d3aVar) {
        int g;
        int g2;
        if (g()) {
            if (d3aVar == null) {
                u59 u59Var = u59.c;
                u59Var.getClass();
                g2 = u59Var.a(getClass()).g(this);
            } else {
                g2 = d3aVar.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            trb.b(qs9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (d3aVar == null) {
            u59 u59Var2 = u59.c;
            u59Var2.getClass();
            g = u59Var2.a(getClass()).g(this);
        } else {
            g = d3aVar.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(jn2 jn2Var) {
        u59 u59Var = u59.c;
        u59Var.getClass();
        d3a a = u59Var.a(getClass());
        yi9 yi9Var = jn2Var.a;
        yi9 yi9Var2 = yi9Var;
        if (yi9Var == null) {
            ?? obj = new Object();
            Charset charset = zx5.a;
            obj.a = jn2Var;
            jn2Var.a = obj;
            yi9Var2 = obj;
        }
        a.i(this, yi9Var2);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u59 u59Var = u59.c;
        u59Var.getClass();
        return u59Var.a(getClass()).e(this, (az4) obj);
    }

    public final boolean g() {
        if ((this.memoizedSerializedSize & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            u59 u59Var = u59.c;
            u59Var.getClass();
            return u59Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            u59 u59Var2 = u59.c;
            u59Var2.getClass();
            int f = u59Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final az4 i() {
        return (az4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            trb.b(qs9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = oa7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        oa7.c(this, sb, 0);
        return sb.toString();
    }
}
