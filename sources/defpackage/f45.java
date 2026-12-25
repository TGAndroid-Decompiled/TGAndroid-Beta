package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class f45 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, f45> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected rtc unknownFields;

    public f45() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = rtc.f;
    }

    public static f45 d(Class cls) {
        f45 f45Var = defaultInstanceMap.get(cls);
        if (f45Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f45Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                fv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (f45Var == null) {
            try {
                f45 f45Var2 = (f45) ((f45) euc.a.allocateInstance(cls)).c(6);
                if (f45Var2 != null) {
                    defaultInstanceMap.put(cls, f45Var2);
                    return f45Var2;
                }
                qac.e();
                return null;
            } catch (InstantiationException e2) {
                wfa.q(e2);
                return null;
            }
        }
        return f45Var;
    }

    public static Object e(Method method, f45 f45Var, Object... objArr) {
        try {
            return method.invoke(f45Var, objArr);
        } catch (IllegalAccessException e) {
            qac.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    qac.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(f45 f45Var, boolean z) {
        byte byteValue = ((Byte) f45Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        gd9 gd9Var = gd9.c;
        gd9Var.getClass();
        boolean d = gd9Var.a(f45Var.getClass()).d(f45Var);
        if (z) {
            f45Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, f45 f45Var) {
        f45Var.h();
        defaultInstanceMap.put(cls, f45Var);
    }

    @Override
    public final int a(jba jbaVar) {
        int h;
        int h2;
        if (g()) {
            if (jbaVar == null) {
                gd9 gd9Var = gd9.c;
                gd9Var.getClass();
                h2 = gd9Var.a(getClass()).h(this);
            } else {
                h2 = jbaVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            qac.g(bxb.i(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (jbaVar == null) {
            gd9 gd9Var2 = gd9.c;
            gd9Var2.getClass();
            h = gd9Var2.a(getClass()).h(this);
        } else {
            h = jbaVar.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(mp2 mp2Var) {
        gd9 gd9Var = gd9.c;
        gd9Var.getClass();
        jba a = gd9Var.a(getClass());
        wvd wvdVar = mp2Var.a;
        if (wvdVar == null) {
            wvdVar = new wvd(mp2Var);
        }
        a.g(this, wvdVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        gd9 gd9Var = gd9.c;
        gd9Var.getClass();
        return gd9Var.a(getClass()).e(this, (f45) obj);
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
            gd9 gd9Var = gd9.c;
            gd9Var.getClass();
            return gd9Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            gd9 gd9Var2 = gd9.c;
            gd9Var2.getClass();
            int f = gd9Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final f45 i() {
        return (f45) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            qac.g(bxb.i(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = dh7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        dh7.c(this, sb, 0);
        return sb.toString();
    }
}
