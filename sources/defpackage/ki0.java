package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class ki0 implements v13, s23, Serializable {
    private final v13 completion;

    public ki0(v13 v13Var) {
        this.completion = v13Var;
    }

    public v13 create(v13 v13Var) {
        v13Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public s23 getCallerFrame() {
        v13 v13Var = this.completion;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }

    public final v13 getCompletion() {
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
        je3 je3Var = (je3) getClass().getAnnotation(je3.class);
        String str2 = null;
        if (je3Var == null) {
            return null;
        }
        int v = je3Var.v();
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
                i3 = je3Var.l()[i];
            }
            fu7 fu7Var = j2e.b;
            fu7 fu7Var2 = j2e.a;
            if (fu7Var == null) {
                try {
                    fu7 fu7Var3 = new fu7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    j2e.b = fu7Var3;
                    fu7Var = fu7Var3;
                } catch (Exception unused2) {
                    j2e.b = fu7Var2;
                    fu7Var = fu7Var2;
                }
            }
            if (fu7Var != fu7Var2 && (method = fu7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = fu7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = fu7Var.c;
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
                str = je3Var.c();
            } else {
                str = str2 + '/' + je3Var.c();
            }
            return new StackTraceElement(str, je3Var.m(), je3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        blf.b(obj);
        return etc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            ki0 ki0Var = this;
            v13 v13Var = ki0Var.completion;
            v13Var.getClass();
            try {
                obj = ki0Var.invokeSuspend(obj);
                if (obj == r23.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new tu9(th);
            }
            ki0Var.releaseIntercepted();
            if (v13Var instanceof ki0) {
                this = v13Var;
            } else {
                v13Var.resumeWith(obj);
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

    public v13 create(Object obj, v13 v13Var) {
        v13Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
