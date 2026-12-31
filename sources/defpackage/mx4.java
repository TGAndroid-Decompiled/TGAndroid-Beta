package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class mx4 extends q3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, mx4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected rgf unknownFields;

    public mx4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = rgf.f;
    }

    public static mx4 d(Class cls) {
        mx4 mx4Var = defaultInstanceMap.get(cls);
        if (mx4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mx4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                lq3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (mx4Var == null) {
            try {
                mx4 mx4Var2 = (mx4) ((mx4) ehf.a.allocateInstance(cls)).c(6);
                if (mx4Var2 != null) {
                    defaultInstanceMap.put(cls, mx4Var2);
                    return mx4Var2;
                }
                une.a();
                return null;
            } catch (InstantiationException e2) {
                qba.p(e2);
                return null;
            }
        }
        return mx4Var;
    }

    public static Object e(Method method, mx4 mx4Var, Object... objArr) {
        try {
            return method.invoke(mx4Var, objArr);
        } catch (IllegalAccessException e) {
            v8f.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    v8f.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(mx4 mx4Var, boolean z) {
        byte byteValue = ((Byte) mx4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        q19 q19Var = q19.c;
        q19Var.getClass();
        boolean e = q19Var.a(mx4Var.getClass()).e(mx4Var);
        if (z) {
            mx4Var.c(2);
        }
        return e;
    }

    public static void j(Class cls, mx4 mx4Var) {
        mx4Var.h();
        defaultInstanceMap.put(cls, mx4Var);
    }

    @Override
    public final int a(gy9 gy9Var) {
        int h;
        int h2;
        if (g()) {
            if (gy9Var == null) {
                q19 q19Var = q19.c;
                q19Var.getClass();
                h2 = q19Var.a(getClass()).h(this);
            } else {
                h2 = gy9Var.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            une.b(loa.k(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (gy9Var == null) {
            q19 q19Var2 = q19.c;
            q19Var2.getClass();
            h = q19Var2.a(getClass()).h(this);
        } else {
            h = gy9Var.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(fl2 fl2Var) {
        q19 q19Var = q19.c;
        q19Var.getClass();
        gy9 a = q19Var.a(getClass());
        tm6 tm6Var = fl2Var.a;
        if (tm6Var == null) {
            tm6Var = new tm6(fl2Var);
        }
        a.d(this, tm6Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q19 q19Var = q19.c;
        q19Var.getClass();
        return q19Var.a(getClass()).f(this, (mx4) obj);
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
            q19 q19Var = q19.c;
            q19Var.getClass();
            return q19Var.a(getClass()).g(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            q19 q19Var2 = q19.c;
            q19Var2.getClass();
            int g = q19Var2.a(getClass()).g(this);
            this.memoizedHashCode = g;
            return g;
        }
        return i;
    }

    public final mx4 i() {
        return (mx4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            une.b(loa.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = o77.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        o77.c(this, sb, 0);
        return sb.toString();
    }
}
