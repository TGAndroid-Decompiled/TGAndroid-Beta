package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
public abstract class rx4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, rx4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected rfc unknownFields;

    public rx4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = rfc.f;
    }

    public static rx4 d(Class cls) {
        rx4 rx4Var = defaultInstanceMap.get(cls);
        if (rx4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rx4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (rx4Var == null) {
            try {
                rx4 rx4Var2 = (rx4) ((rx4) cgc.a.allocateInstance(cls)).c(6);
                if (rx4Var2 != null) {
                    defaultInstanceMap.put(cls, rx4Var2);
                    return rx4Var2;
                }
                jnb.c();
                return null;
            } catch (InstantiationException e2) {
                bqa.k(e2);
                return null;
            }
        }
        return rx4Var;
    }

    public static Object e(Method method, rx4 rx4Var, Object... objArr) {
        try {
            return method.invoke(rx4Var, objArr);
        } catch (IllegalAccessException e) {
            qkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    qkc.f("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(rx4 rx4Var, boolean z) {
        byte byteValue = ((Byte) rx4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        x19 x19Var = x19.c;
        x19Var.getClass();
        boolean d = x19Var.a(rx4Var.getClass()).d(rx4Var);
        if (z) {
            rx4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, rx4 rx4Var) {
        rx4Var.h();
        defaultInstanceMap.put(cls, rx4Var);
    }

    @Override
    public final int a(oz9 oz9Var) {
        int g;
        int g2;
        if (g()) {
            if (oz9Var == null) {
                x19 x19Var = x19.c;
                x19Var.getClass();
                g2 = x19Var.a(getClass()).g(this);
            } else {
                g2 = oz9Var.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            jnb.g(cn9.k(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (oz9Var == null) {
            x19 x19Var2 = x19.c;
            x19Var2.getClass();
            g = x19Var2.a(getClass()).g(this);
        } else {
            g = oz9Var.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(om2 om2Var) {
        x19 x19Var = x19.c;
        x19Var.getClass();
        oz9 a = x19Var.a(getClass());
        uu2 uu2Var = om2Var.a;
        uu2 uu2Var2 = uu2Var;
        if (uu2Var == null) {
            ?? obj = new Object();
            Charset charset = jv5.a;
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
        x19 x19Var = x19.c;
        x19Var.getClass();
        return x19Var.a(getClass()).e(this, (rx4) obj);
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
            x19 x19Var = x19.c;
            x19Var.getClass();
            return x19Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            x19 x19Var2 = x19.c;
            x19Var2.getClass();
            int f = x19Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final rx4 i() {
        return (rx4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            jnb.g(cn9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = f87.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        f87.c(this, sb, 0);
        return sb.toString();
    }
}
