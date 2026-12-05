package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class og0 implements wy2, tz2, Serializable {
    private final wy2 completion;

    public og0(wy2 wy2Var) {
        this.completion = wy2Var;
    }

    public wy2 create(wy2 wy2Var) {
        wy2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override
    public tz2 getCallerFrame() {
        wy2 wy2Var = this.completion;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    public final wy2 getCompletion() {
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
        fb3 fb3Var = (fb3) getClass().getAnnotation(fb3.class);
        String str2 = null;
        if (fb3Var == null) {
            return null;
        }
        int v = fb3Var.v();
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
                i3 = fb3Var.l()[i];
            }
            ol7 ol7Var = vnd.b;
            ol7 ol7Var2 = vnd.a;
            if (ol7Var == null) {
                try {
                    ol7 ol7Var3 = new ol7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    vnd.b = ol7Var3;
                    ol7Var = ol7Var3;
                } catch (Exception unused2) {
                    vnd.b = ol7Var2;
                    ol7Var = ol7Var2;
                }
            }
            if (ol7Var != ol7Var2 && (method = ol7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = ol7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = ol7Var.c;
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
                str = fb3Var.c();
            } else {
                str = str2 + '/' + fb3Var.c();
            }
            return new StackTraceElement(str, fb3Var.m(), fb3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        e6f.b(obj);
        return vgc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            og0 og0Var = this;
            wy2 wy2Var = og0Var.completion;
            wy2Var.getClass();
            try {
                obj = og0Var.invokeSuspend(obj);
                if (obj == sz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new xk9(th);
            }
            og0Var.releaseIntercepted();
            if (wy2Var instanceof og0) {
                this = wy2Var;
            } else {
                wy2Var.resumeWith(obj);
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

    public wy2 create(Object obj, wy2 wy2Var) {
        wy2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
