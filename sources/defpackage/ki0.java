package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class ki0 implements x13, u23, Serializable {
    private final x13 completion;

    public ki0(x13 x13Var) {
        this.completion = x13Var;
    }

    public x13 create(x13 x13Var) {
        x13Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public u23 getCallerFrame() {
        x13 x13Var = this.completion;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }

    public final x13 getCompletion() {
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
        le3 le3Var = (le3) getClass().getAnnotation(le3.class);
        String str2 = null;
        if (le3Var == null) {
            return null;
        }
        int v = le3Var.v();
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
                i3 = le3Var.l()[i];
            }
            tu7 tu7Var = q3e.b;
            tu7 tu7Var2 = q3e.a;
            if (tu7Var == null) {
                try {
                    tu7 tu7Var3 = new tu7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    q3e.b = tu7Var3;
                    tu7Var = tu7Var3;
                } catch (Exception unused2) {
                    q3e.b = tu7Var2;
                    tu7Var = tu7Var2;
                }
            }
            if (tu7Var != tu7Var2 && (method = tu7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = tu7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = tu7Var.c;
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
                str = le3Var.c();
            } else {
                str = str2 + '/' + le3Var.c();
            }
            return new StackTraceElement(str, le3Var.m(), le3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        jmf.b(obj);
        return nuc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            ki0 ki0Var = this;
            x13 x13Var = ki0Var.completion;
            x13Var.getClass();
            try {
                obj = ki0Var.invokeSuspend(obj);
                if (obj == t23.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new tv9(th);
            }
            ki0Var.releaseIntercepted();
            if (x13Var instanceof ki0) {
                this = x13Var;
            } else {
                x13Var.resumeWith(obj);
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

    public x13 create(Object obj, x13 x13Var) {
        x13Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
