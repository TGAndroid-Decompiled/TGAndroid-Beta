package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
public abstract class sx4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, sx4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected sfc unknownFields;

    public sx4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = sfc.f;
    }

    public static sx4 d(Class cls) {
        sx4 sx4Var = defaultInstanceMap.get(cls);
        if (sx4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                sx4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (sx4Var == null) {
            try {
                sx4 sx4Var2 = (sx4) ((sx4) dgc.a.allocateInstance(cls)).c(6);
                if (sx4Var2 != null) {
                    defaultInstanceMap.put(cls, sx4Var2);
                    return sx4Var2;
                }
                knb.c();
                return null;
            } catch (InstantiationException e2) {
                cqa.k(e2);
                return null;
            }
        }
        return sx4Var;
    }

    public static Object e(Method method, sx4 sx4Var, Object... objArr) {
        try {
            return method.invoke(sx4Var, objArr);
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

    public static final boolean f(sx4 sx4Var, boolean z) {
        byte byteValue = ((Byte) sx4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        y19 y19Var = y19.c;
        y19Var.getClass();
        boolean d = y19Var.a(sx4Var.getClass()).d(sx4Var);
        if (z) {
            sx4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, sx4 sx4Var) {
        sx4Var.h();
        defaultInstanceMap.put(cls, sx4Var);
    }

    @Override
    public final int a(pz9 pz9Var) {
        int g;
        int g2;
        if (g()) {
            if (pz9Var == null) {
                y19 y19Var = y19.c;
                y19Var.getClass();
                g2 = y19Var.a(getClass()).g(this);
            } else {
                g2 = pz9Var.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            knb.g(dn9.k(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (pz9Var == null) {
            y19 y19Var2 = y19.c;
            y19Var2.getClass();
            g = y19Var2.a(getClass()).g(this);
        } else {
            g = pz9Var.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(om2 om2Var) {
        y19 y19Var = y19.c;
        y19Var.getClass();
        pz9 a = y19Var.a(getClass());
        uu2 uu2Var = om2Var.a;
        uu2 uu2Var2 = uu2Var;
        if (uu2Var == null) {
            ?? obj = new Object();
            Charset charset = kv5.a;
            obj.a = om2Var;
            om2Var.a = obj;
            uu2Var2 = obj;
        }
        a.i(this, uu2Var2);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        y19 y19Var = y19.c;
        y19Var.getClass();
        return y19Var.a(getClass()).e(this, (sx4) obj);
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
            y19 y19Var = y19.c;
            y19Var.getClass();
            return y19Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            y19 y19Var2 = y19.c;
            y19Var2.getClass();
            int f = y19Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final sx4 i() {
        return (sx4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            knb.g(dn9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = g87.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        g87.c(this, sb, 0);
        return sb.toString();
    }
}
