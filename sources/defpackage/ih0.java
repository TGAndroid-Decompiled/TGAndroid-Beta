package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class ih0 implements hx2, ey2, Serializable {
    private final hx2 completion;

    public ih0(hx2 hx2Var) {
        this.completion = hx2Var;
    }

    public hx2 create(hx2 hx2Var) {
        hx2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public ey2 getCallerFrame() {
        hx2 hx2Var = this.completion;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }

    public final hx2 getCompletion() {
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
        t93 t93Var = (t93) getClass().getAnnotation(t93.class);
        String str2 = null;
        if (t93Var == null) {
            return null;
        }
        int v = t93Var.v();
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
                i3 = t93Var.l()[i];
            }
            lk7 lk7Var = rog.b;
            lk7 lk7Var2 = rog.a;
            if (lk7Var == null) {
                try {
                    lk7 lk7Var3 = new lk7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    rog.b = lk7Var3;
                    lk7Var = lk7Var3;
                } catch (Exception unused2) {
                    rog.b = lk7Var2;
                    lk7Var = lk7Var2;
                }
            }
            if (lk7Var != lk7Var2 && (method = lk7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = lk7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = lk7Var.c;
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
                str = t93Var.c();
            } else {
                str = str2 + '/' + t93Var.c();
            }
            return new StackTraceElement(str, t93Var.m(), t93Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        x7i.b(obj);
        return fgf.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            ih0 ih0Var = this;
            hx2 hx2Var = ih0Var.completion;
            hx2Var.getClass();
            try {
                obj = ih0Var.invokeSuspend(obj);
                if (obj == dy2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new oi9(th);
            }
            ih0Var.releaseIntercepted();
            if (hx2Var instanceof ih0) {
                this = hx2Var;
            } else {
                hx2Var.resumeWith(obj);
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

    public hx2 create(Object obj, hx2 hx2Var) {
        hx2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
