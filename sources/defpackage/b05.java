package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class b05 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, b05> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected v4f unknownFields;

    public b05() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = v4f.f;
    }

    public static b05 d(Class cls) {
        b05 b05Var = defaultInstanceMap.get(cls);
        if (b05Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                b05Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                as3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (b05Var == null) {
            try {
                b05 b05Var2 = (b05) ((b05) j5f.a.allocateInstance(cls)).c(6);
                if (b05Var2 != null) {
                    defaultInstanceMap.put(cls, b05Var2);
                    return b05Var2;
                }
                vce.a();
                return null;
            } catch (InstantiationException e2) {
                t6a.q(e2);
                return null;
            }
        }
        return b05Var;
    }

    public static Object e(Method method, b05 b05Var, Object... objArr) {
        try {
            return method.invoke(b05Var, objArr);
        } catch (IllegalAccessException e) {
            wte.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    wte.i("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(b05 b05Var, boolean z) {
        byte byteValue = ((Byte) b05Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        f59 f59Var = f59.c;
        f59Var.getClass();
        boolean d = f59Var.a(b05Var.getClass()).d(b05Var);
        if (z) {
            b05Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, b05 b05Var) {
        b05Var.h();
        defaultInstanceMap.put(cls, b05Var);
    }

    @Override
    public final int a(j2a j2aVar) {
        int h;
        int h2;
        if (g()) {
            if (j2aVar == null) {
                f59 f59Var = f59.c;
                f59Var.getClass();
                h2 = f59Var.a(getClass()).h(this);
            } else {
                h2 = j2aVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            vce.b(emb.j(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (j2aVar == null) {
            f59 f59Var2 = f59.c;
            f59Var2.getClass();
            h = f59Var2.a(getClass()).h(this);
        } else {
            h = j2aVar.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(rm2 rm2Var) {
        f59 f59Var = f59.c;
        f59Var.getClass();
        j2a a = f59Var.a(getClass());
        u6g u6gVar = rm2Var.a;
        if (u6gVar == null) {
            u6gVar = new u6g(rm2Var);
        }
        a.g(this, u6gVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f59 f59Var = f59.c;
        f59Var.getClass();
        return f59Var.a(getClass()).e(this, (b05) obj);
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
            f59 f59Var = f59.c;
            f59Var.getClass();
            return f59Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            f59 f59Var2 = f59.c;
            f59Var2.getClass();
            int f = f59Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final b05 i() {
        return (b05) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            vce.b(emb.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ka7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ka7.c(this, sb, 0);
        return sb.toString();
    }
}
