package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class bw4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, bw4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ucc unknownFields;

    public bw4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ucc.f;
    }

    public static bw4 d(Class cls) {
        bw4 bw4Var = defaultInstanceMap.get(cls);
        if (bw4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bw4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bw4Var == null) {
            try {
                bw4 bw4Var2 = (bw4) ((bw4) fdc.a.allocateInstance(cls)).c(6);
                if (bw4Var2 != null) {
                    defaultInstanceMap.put(cls, bw4Var2);
                    return bw4Var2;
                }
                okb.c();
                return null;
            } catch (InstantiationException e2) {
                ou9.i(e2);
                return null;
            }
        }
        return bw4Var;
    }

    public static Object e(Method method, bw4 bw4Var, Object... objArr) {
        try {
            return method.invoke(bw4Var, objArr);
        } catch (IllegalAccessException e) {
            okb.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    okb.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(bw4 bw4Var, boolean z) {
        byte byteValue = ((Byte) bw4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        dz8 dz8Var = dz8.c;
        dz8Var.getClass();
        boolean d = dz8Var.a(bw4Var.getClass()).d(bw4Var);
        if (z) {
            bw4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, bw4 bw4Var) {
        bw4Var.h();
        defaultInstanceMap.put(cls, bw4Var);
    }

    @Override
    public final int a(yw9 yw9Var) {
        int h;
        int h2;
        if (g()) {
            if (yw9Var == null) {
                dz8 dz8Var = dz8.c;
                dz8Var.getClass();
                h2 = dz8Var.a(getClass()).h(this);
            } else {
                h2 = yw9Var.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            okb.g(mk9.k(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (yw9Var == null) {
            dz8 dz8Var2 = dz8.c;
            dz8Var2.getClass();
            h = dz8Var2.a(getClass()).h(this);
        } else {
            h = yw9Var.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(em2 em2Var) {
        dz8 dz8Var = dz8.c;
        dz8Var.getClass();
        yw9 a = dz8Var.a(getClass());
        jcd jcdVar = em2Var.a;
        if (jcdVar == null) {
            jcdVar = new jcd(em2Var);
        }
        a.g(this, jcdVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        dz8 dz8Var = dz8.c;
        dz8Var.getClass();
        return dz8Var.a(getClass()).e(this, (bw4) obj);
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
            dz8 dz8Var = dz8.c;
            dz8Var.getClass();
            return dz8Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            dz8 dz8Var2 = dz8.c;
            dz8Var2.getClass();
            int f = dz8Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final bw4 i() {
        return (bw4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            okb.g(mk9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = f67.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        f67.c(this, sb, 0);
        return sb.toString();
    }
}
