package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class c05 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, c05> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected n8f unknownFields;

    public c05() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = n8f.f;
    }

    public static c05 d(Class cls) {
        c05 c05Var = defaultInstanceMap.get(cls);
        if (c05Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                c05Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                bs3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (c05Var == null) {
            try {
                c05 c05Var2 = (c05) ((c05) a9f.a.allocateInstance(cls)).c(6);
                if (c05Var2 != null) {
                    defaultInstanceMap.put(cls, c05Var2);
                    return c05Var2;
                }
                rfe.a();
                return null;
            } catch (InstantiationException e2) {
                xha.p(e2);
                return null;
            }
        }
        return c05Var;
    }

    public static Object e(Method method, c05 c05Var, Object... objArr) {
        try {
            return method.invoke(c05Var, objArr);
        } catch (IllegalAccessException e) {
            cze.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    cze.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(c05 c05Var, boolean z) {
        byte byteValue = ((Byte) c05Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        x69 x69Var = x69.c;
        x69Var.getClass();
        boolean d = x69Var.a(c05Var.getClass()).d(c05Var);
        if (z) {
            c05Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, c05 c05Var) {
        c05Var.h();
        defaultInstanceMap.put(cls, c05Var);
    }

    @Override
    public final int a(e4a e4aVar) {
        int h;
        int h2;
        if (g()) {
            if (e4aVar == null) {
                x69 x69Var = x69.c;
                x69Var.getClass();
                h2 = x69Var.a(getClass()).h(this);
            } else {
                h2 = e4aVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            rfe.b(mob.j(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (e4aVar == null) {
            x69 x69Var2 = x69.c;
            x69Var2.getClass();
            h = x69Var2.a(getClass()).h(this);
        } else {
            h = e4aVar.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(sm2 sm2Var) {
        x69 x69Var = x69.c;
        x69Var.getClass();
        e4a a = x69Var.a(getClass());
        oag oagVar = sm2Var.a;
        if (oagVar == null) {
            oagVar = new oag(sm2Var);
        }
        a.g(this, oagVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        x69 x69Var = x69.c;
        x69Var.getClass();
        return x69Var.a(getClass()).e(this, (c05) obj);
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
            x69 x69Var = x69.c;
            x69Var.getClass();
            return x69Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            x69 x69Var2 = x69.c;
            x69Var2.getClass();
            int f = x69Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final c05 i() {
        return (c05) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            rfe.b(mob.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = qb7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        qb7.c(this, sb, 0);
        return sb.toString();
    }
}
