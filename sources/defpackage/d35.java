package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class d35 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, d35> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ssc unknownFields;

    public d35() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ssc.f;
    }

    public static d35 d(Class cls) {
        d35 d35Var = defaultInstanceMap.get(cls);
        if (d35Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                d35Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                au3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (d35Var == null) {
            try {
                d35 d35Var2 = (d35) ((d35) ftc.a.allocateInstance(cls)).c(6);
                if (d35Var2 != null) {
                    defaultInstanceMap.put(cls, d35Var2);
                    return d35Var2;
                }
                wzb.a();
                return null;
            } catch (InstantiationException e2) {
                ffa.o(e2);
                return null;
            }
        }
        return d35Var;
    }

    public static Object e(Method method, d35 d35Var, Object... objArr) {
        try {
            return method.invoke(d35Var, objArr);
        } catch (IllegalAccessException e) {
            nhc.k("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nhc.k("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(d35 d35Var, boolean z) {
        byte byteValue = ((Byte) d35Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        oc9 oc9Var = oc9.c;
        oc9Var.getClass();
        boolean d = oc9Var.a(d35Var.getClass()).d(d35Var);
        if (z) {
            d35Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, d35 d35Var) {
        d35Var.h();
        defaultInstanceMap.put(cls, d35Var);
    }

    @Override
    public final int a(vaa vaaVar) {
        int h;
        int h2;
        if (g()) {
            if (vaaVar == null) {
                oc9 oc9Var = oc9.c;
                oc9Var.getClass();
                h2 = oc9Var.a(getClass()).h(this);
            } else {
                h2 = vaaVar.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            wzb.b(le9.l(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (vaaVar == null) {
            oc9 oc9Var2 = oc9.c;
            oc9Var2.getClass();
            h = oc9Var2.a(getClass()).h(this);
        } else {
            h = vaaVar.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(mo2 mo2Var) {
        oc9 oc9Var = oc9.c;
        oc9Var.getClass();
        vaa a = oc9Var.a(getClass());
        sud sudVar = mo2Var.a;
        if (sudVar == null) {
            sudVar = new sud(mo2Var);
        }
        a.g(this, sudVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        oc9 oc9Var = oc9.c;
        oc9Var.getClass();
        return oc9Var.a(getClass()).e(this, (d35) obj);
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
            oc9 oc9Var = oc9.c;
            oc9Var.getClass();
            return oc9Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            oc9 oc9Var2 = oc9.c;
            oc9Var2.getClass();
            int f = oc9Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final d35 i() {
        return (d35) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            wzb.b(le9.l(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = gg7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        gg7.c(this, sb, 0);
        return sb.toString();
    }
}
