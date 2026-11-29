package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class qg0 implements fy2, cz2, Serializable {
    private final fy2 completion;

    public qg0(fy2 fy2Var) {
        this.completion = fy2Var;
    }

    public fy2 create(fy2 fy2Var) {
        fy2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override
    public cz2 getCallerFrame() {
        fy2 fy2Var = this.completion;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }

    public final fy2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        Integer num;
        int i2;
        oa3 oa3Var = (oa3) getClass().getAnnotation(oa3.class);
        String str2 = null;
        if (oa3Var == null) {
            return null;
        }
        int v = oa3Var.v();
        if (v <= 1) {
            int i3 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this);
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    i2 = 0;
                }
                i = i2 - 1;
            } catch (Exception unused) {
                i = -1;
            }
            if (i >= 0) {
                i3 = oa3Var.l()[i];
            }
            cj7 cj7Var = wid.b;
            cj7 cj7Var2 = wid.a;
            if (cj7Var == null) {
                try {
                    cj7 cj7Var3 = new cj7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    wid.b = cj7Var3;
                    cj7Var = cj7Var3;
                } catch (Exception unused2) {
                    wid.b = cj7Var2;
                    cj7Var = cj7Var2;
                }
            }
            if (cj7Var != cj7Var2 && (method = cj7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = cj7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = cj7Var.c;
                if (method3 != null) {
                    obj = method3.invoke(invoke2, null);
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str2 = obj;
                }
            }
            if (str2 == null) {
                str = oa3Var.c();
            } else {
                str = str2 + '/' + oa3Var.c();
            }
            return new StackTraceElement(str, oa3Var.m(), oa3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        w0f.b(obj);
        return icc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            qg0 qg0Var = this;
            fy2 fy2Var = qg0Var.completion;
            fy2Var.getClass();
            try {
                obj = qg0Var.invokeSuspend(obj);
                if (obj == bz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new ah9(th);
            }
            qg0Var.releaseIntercepted();
            if (fy2Var instanceof qg0) {
                this = fy2Var;
            } else {
                fy2Var.resumeWith(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public fy2 create(Object obj, fy2 fy2Var) {
        fy2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
