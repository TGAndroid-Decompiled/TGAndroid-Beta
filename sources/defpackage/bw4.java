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
    protected qdc unknownFields;

    public bw4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = qdc.f;
    }

    public static bw4 d(Class cls) {
        bw4 bw4Var = defaultInstanceMap.get(cls);
        if (bw4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bw4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                js3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bw4Var == null) {
            try {
                bw4 bw4Var2 = (bw4) ((bw4) bec.a.allocateInstance(cls)).c(6);
                if (bw4Var2 != null) {
                    defaultInstanceMap.put(cls, bw4Var2);
                    return bw4Var2;
                }
                llb.c();
                return null;
            } catch (InstantiationException e2) {
                qja.k(e2);
                return null;
            }
        }
        return bw4Var;
    }

    public static Object e(Method method, bw4 bw4Var, Object... objArr) {
        try {
            return method.invoke(bw4Var, objArr);
        } catch (IllegalAccessException e) {
            fhc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    fhc.g("Unexpected exception thrown by generated accessor method.", cause);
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
        d09 d09Var = d09.c;
        d09Var.getClass();
        boolean d = d09Var.a(bw4Var.getClass()).d(bw4Var);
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
    public final int a(wx9 wx9Var) {
        int h;
        int h2;
        if (g()) {
            if (wx9Var == null) {
                d09 d09Var = d09.c;
                d09Var.getClass();
                h2 = d09Var.a(getClass()).h(this);
            } else {
                h2 = wx9Var.h(this);
            }
            if (h2 >= 0) {
                return h2;
            }
            llb.g(jl9.j(h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (wx9Var == null) {
            d09 d09Var2 = d09.c;
            d09Var2.getClass();
            h = d09Var2.a(getClass()).h(this);
        } else {
            h = wx9Var.h(this);
        }
        k(h);
        return h;
    }

    @Override
    public final void b(hl2 hl2Var) {
        d09 d09Var = d09.c;
        d09Var.getClass();
        wx9 a = d09Var.a(getClass());
        pdd pddVar = hl2Var.a;
        if (pddVar == null) {
            pddVar = new pdd(hl2Var);
        }
        a.g(this, pddVar);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d09 d09Var = d09.c;
        d09Var.getClass();
        return d09Var.a(getClass()).e(this, (bw4) obj);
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
            d09 d09Var = d09.c;
            d09Var.getClass();
            return d09Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            d09 d09Var2 = d09.c;
            d09Var2.getClass();
            int f = d09Var2.a(getClass()).f(this);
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
            llb.g(jl9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = n67.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        n67.c(this, sb, 0);
        return sb.toString();
    }
}
