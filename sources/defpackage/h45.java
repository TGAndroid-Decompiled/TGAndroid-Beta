package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class h45 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, h45> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected avc unknownFields;

    public h45() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = avc.f;
    }

    public static h45 d(Class cls) {
        h45 h45Var = defaultInstanceMap.get(cls);
        if (h45Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                h45Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                hv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (h45Var == null) {
            try {
                h45 h45Var2 = (h45) ((h45) nvc.a.allocateInstance(cls)).c(6);
                if (h45Var2 != null) {
                    defaultInstanceMap.put(cls, h45Var2);
                    return h45Var2;
                }
                w5c.e();
                return null;
            } catch (InstantiationException e2) {
                vga.q(e2);
                return null;
            }
        }
        return h45Var;
    }

    public static Object e(Method method, h45 h45Var, Object... objArr) {
        try {
            return method.invoke(h45Var, objArr);
        } catch (IllegalAccessException e) {
            w5c.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    w5c.i("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(h45 h45Var, boolean z) {
        byte byteValue = ((Byte) h45Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        ge9 ge9Var = ge9.c;
        ge9Var.getClass();
        boolean d = ge9Var.a(h45Var.getClass()).d(h45Var);
        if (z) {
            h45Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, h45 h45Var) {
        h45Var.h();
        defaultInstanceMap.put(cls, h45Var);
    }

    @Override
    public final int a(jca jcaVar) {
        int h;
        int h2;
        if (g()) {
            if (jcaVar == null) {
                ge9 ge9Var = ge9.c;
                ge9Var.getClass();
                h2 = ge9Var.a(getClass()).h(this);
            } else {
                h2 = jcaVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            w5c.h(dg9.m(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (jcaVar == null) {
            ge9 ge9Var2 = ge9.c;
            ge9Var2.getClass();
            h = ge9Var2.a(getClass()).h(this);
        } else {
            h = jcaVar.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(op2 op2Var) {
        ge9 ge9Var = ge9.c;
        ge9Var.getClass();
        jca a = ge9Var.a(getClass());
        fxd fxdVar = op2Var.a;
        if (fxdVar == null) {
            fxdVar = new fxd(op2Var);
        }
        a.g(this, fxdVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ge9 ge9Var = ge9.c;
        ge9Var.getClass();
        return ge9Var.a(getClass()).e(this, (h45) obj);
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
            ge9 ge9Var = ge9.c;
            ge9Var.getClass();
            return ge9Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            ge9 ge9Var2 = ge9.c;
            ge9Var2.getClass();
            int f = ge9Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final h45 i() {
        return (h45) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            w5c.h(dg9.m(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = sh7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        sh7.c(this, sb, 0);
        return sb.toString();
    }
}
