package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class gz4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, gz4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected rmc unknownFields;

    public gz4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = rmc.f;
    }

    public static gz4 d(Class cls) {
        gz4 gz4Var = defaultInstanceMap.get(cls);
        if (gz4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                gz4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                xu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (gz4Var == null) {
            try {
                gz4 gz4Var2 = (gz4) ((gz4) fnc.a.allocateInstance(cls)).c(6);
                if (gz4Var2 != null) {
                    defaultInstanceMap.put(cls, gz4Var2);
                    return gz4Var2;
                }
                cub.a();
                return null;
            } catch (InstantiationException e2) {
                ila.m(e2);
                return null;
            }
        }
        return gz4Var;
    }

    public static Object e(Method method, gz4 gz4Var, Object... objArr) {
        try {
            return method.invoke(gz4Var, objArr);
        } catch (IllegalAccessException e) {
            xhc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    xhc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(gz4 gz4Var, boolean z) {
        byte byteValue = ((Byte) gz4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        q79 q79Var = q79.c;
        q79Var.getClass();
        boolean d = q79Var.a(gz4Var.getClass()).d(gz4Var);
        if (z) {
            gz4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, gz4 gz4Var) {
        gz4Var.h();
        defaultInstanceMap.put(cls, gz4Var);
    }

    @Override
    public final int a(z4a z4aVar) {
        int h;
        int h2;
        if (g()) {
            if (z4aVar == null) {
                q79 q79Var = q79.c;
                q79Var.getClass();
                h2 = q79Var.a(getClass()).h(this);
            } else {
                h2 = z4aVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            cub.b(nu9.k(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (z4aVar == null) {
            q79 q79Var2 = q79.c;
            q79Var2.getClass();
            h = q79Var2.a(getClass()).h(this);
        } else {
            h = z4aVar.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(hn2 hn2Var) {
        q79 q79Var = q79.c;
        q79Var.getClass();
        z4a a = q79Var.a(getClass());
        mnd mndVar = hn2Var.a;
        if (mndVar == null) {
            mndVar = new mnd(hn2Var);
        }
        a.g(this, mndVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q79 q79Var = q79.c;
        q79Var.getClass();
        return q79Var.a(getClass()).e(this, (gz4) obj);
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
            q79 q79Var = q79.c;
            q79Var.getClass();
            return q79Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            q79 q79Var2 = q79.c;
            q79Var2.getClass();
            int f = q79Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final gz4 i() {
        return (gz4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            cub.b(nu9.k(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = sb7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        sb7.c(this, sb, 0);
        return sb.toString();
    }
}
