package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
public abstract class jy4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, jy4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected yhc unknownFields;

    public jy4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = yhc.f;
    }

    public static jy4 d(Class cls) {
        jy4 jy4Var = defaultInstanceMap.get(cls);
        if (jy4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                jy4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                fu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (jy4Var == null) {
            try {
                jy4 jy4Var2 = (jy4) ((jy4) jic.a.allocateInstance(cls)).c(6);
                if (jy4Var2 != null) {
                    defaultInstanceMap.put(cls, jy4Var2);
                    return jy4Var2;
                }
                xpb.b();
                return null;
            } catch (InstantiationException e2) {
                sma.l(e2);
                return null;
            }
        }
        return jy4Var;
    }

    public static Object e(Method method, jy4 jy4Var, Object... objArr) {
        try {
            return method.invoke(jy4Var, objArr);
        } catch (IllegalAccessException e) {
            odc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    odc.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(jy4 jy4Var, boolean z) {
        byte byteValue = ((Byte) jy4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        o49 o49Var = o49.c;
        o49Var.getClass();
        boolean d = o49Var.a(jy4Var.getClass()).d(jy4Var);
        if (z) {
            jy4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, jy4 jy4Var) {
        jy4Var.h();
        defaultInstanceMap.put(cls, jy4Var);
    }

    @Override
    public final int a(t1a t1aVar) {
        int g;
        int g2;
        if (g()) {
            if (t1aVar == null) {
                o49 o49Var = o49.c;
                o49Var.getClass();
                g2 = o49Var.a(getClass()).g(this);
            } else {
                g2 = t1aVar.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            xpb.d(gp9.k(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (t1aVar == null) {
            o49 o49Var2 = o49.c;
            o49Var2.getClass();
            g = o49Var2.a(getClass()).g(this);
        } else {
            g = t1aVar.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(xm2 xm2Var) {
        o49 o49Var = o49.c;
        o49Var.getClass();
        t1a a = o49Var.a(getClass());
        a55 a55Var = xm2Var.a;
        a55 a55Var2 = a55Var;
        if (a55Var == null) {
            ?? obj = new Object();
            Charset charset = ax5.a;
            obj.a = xm2Var;
            xm2Var.a = obj;
            a55Var2 = obj;
        }
        a.i(this, a55Var2);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o49 o49Var = o49.c;
        o49Var.getClass();
        return o49Var.a(getClass()).e(this, (jy4) obj);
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
            o49 o49Var = o49.c;
            o49Var.getClass();
            return o49Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            o49 o49Var2 = o49.c;
            o49Var2.getClass();
            int f = o49Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final jy4 i() {
        return (jy4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            xpb.d(gp9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = p97.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        p97.c(this, sb, 0);
        return sb.toString();
    }
}
