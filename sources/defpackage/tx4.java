package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
public abstract class tx4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, tx4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected sfc unknownFields;

    public tx4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = sfc.f;
    }

    public static tx4 d(Class cls) {
        tx4 tx4Var = defaultInstanceMap.get(cls);
        if (tx4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                tx4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                yt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (tx4Var == null) {
            try {
                tx4 tx4Var2 = (tx4) ((tx4) dgc.a.allocateInstance(cls)).c(6);
                if (tx4Var2 != null) {
                    defaultInstanceMap.put(cls, tx4Var2);
                    return tx4Var2;
                }
                knb.c();
                return null;
            } catch (InstantiationException e2) {
                cqa.k(e2);
                return null;
            }
        }
        return tx4Var;
    }

    public static Object e(Method method, tx4 tx4Var, Object... objArr) {
        try {
            return method.invoke(tx4Var, objArr);
        } catch (IllegalAccessException e) {
            rkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    rkc.f("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(tx4 tx4Var, boolean z) {
        byte byteValue = ((Byte) tx4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        y19 y19Var = y19.c;
        y19Var.getClass();
        boolean d = y19Var.a(tx4Var.getClass()).d(tx4Var);
        if (z) {
            tx4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, tx4 tx4Var) {
        tx4Var.h();
        defaultInstanceMap.put(cls, tx4Var);
    }

    @Override
    public final int a(pz9 pz9Var) {
        int g;
        int g2;
        if (g()) {
            if (pz9Var == null) {
                y19 y19Var = y19.c;
                y19Var.getClass();
                g2 = y19Var.a(getClass()).g(this);
            } else {
                g2 = pz9Var.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            knb.g(ep9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (pz9Var == null) {
            y19 y19Var2 = y19.c;
            y19Var2.getClass();
            g = y19Var2.a(getClass()).g(this);
        } else {
            g = pz9Var.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(pm2 pm2Var) {
        y19 y19Var = y19.c;
        y19Var.getClass();
        pz9 a = y19Var.a(getClass());
        vu2 vu2Var = pm2Var.a;
        vu2 vu2Var2 = vu2Var;
        if (vu2Var == null) {
            ?? obj = new Object();
            Charset charset = lv5.a;
            obj.a = pm2Var;
            pm2Var.a = obj;
            vu2Var2 = obj;
        }
        a.i(this, vu2Var2);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        y19 y19Var = y19.c;
        y19Var.getClass();
        return y19Var.a(getClass()).e(this, (tx4) obj);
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
            y19 y19Var = y19.c;
            y19Var.getClass();
            return y19Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            y19 y19Var2 = y19.c;
            y19Var2.getClass();
            int f = y19Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final tx4 i() {
        return (tx4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            knb.g(ep9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = h87.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        h87.c(this, sb, 0);
        return sb.toString();
    }
}
