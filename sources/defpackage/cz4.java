package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
public abstract class cz4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, cz4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ckc unknownFields;

    public cz4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ckc.f;
    }

    public static cz4 d(Class cls) {
        cz4 cz4Var = defaultInstanceMap.get(cls);
        if (cz4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                cz4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (cz4Var == null) {
            try {
                cz4 cz4Var2 = (cz4) ((cz4) nkc.a.allocateInstance(cls)).c(6);
                if (cz4Var2 != null) {
                    defaultInstanceMap.put(cls, cz4Var2);
                    return cz4Var2;
                }
                vrb.a();
                return null;
            } catch (InstantiationException e2) {
                mja.l(e2);
                return null;
            }
        }
        return cz4Var;
    }

    public static Object e(Method method, cz4 cz4Var, Object... objArr) {
        try {
            return method.invoke(cz4Var, objArr);
        } catch (IllegalAccessException e) {
            rfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    rfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(cz4 cz4Var, boolean z) {
        byte byteValue = ((Byte) cz4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        w59 w59Var = w59.c;
        w59Var.getClass();
        boolean d = w59Var.a(cz4Var.getClass()).d(cz4Var);
        if (z) {
            cz4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, cz4 cz4Var) {
        cz4Var.h();
        defaultInstanceMap.put(cls, cz4Var);
    }

    @Override
    public final int a(f3a f3aVar) {
        int g;
        int g2;
        if (g()) {
            if (f3aVar == null) {
                w59 w59Var = w59.c;
                w59Var.getClass();
                g2 = w59Var.a(getClass()).g(this);
            } else {
                g2 = f3aVar.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            vrb.b(ss9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (f3aVar == null) {
            w59 w59Var2 = w59.c;
            w59Var2.getClass();
            g = w59Var2.a(getClass()).g(this);
        } else {
            g = f3aVar.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(jn2 jn2Var) {
        w59 w59Var = w59.c;
        w59Var.getClass();
        f3a a = w59Var.a(getClass());
        aj9 aj9Var = jn2Var.a;
        aj9 aj9Var2 = aj9Var;
        if (aj9Var == null) {
            ?? obj = new Object();
            Charset charset = by5.a;
            obj.a = jn2Var;
            jn2Var.a = obj;
            aj9Var2 = obj;
        }
        a.i(this, aj9Var2);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w59 w59Var = w59.c;
        w59Var.getClass();
        return w59Var.a(getClass()).e(this, (cz4) obj);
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
            w59 w59Var = w59.c;
            w59Var.getClass();
            return w59Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            w59 w59Var2 = w59.c;
            w59Var2.getClass();
            int f = w59Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final cz4 i() {
        return (cz4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            vrb.b(ss9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = qa7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        qa7.c(this, sb, 0);
        return sb.toString();
    }
}
