package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class oh0 implements wy2, tz2, Serializable {
    private final wy2 completion;

    public oh0(wy2 wy2Var) {
        this.completion = wy2Var;
    }

    public wy2 create(wy2 wy2Var) {
        wy2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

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
        hb3 hb3Var = (hb3) getClass().getAnnotation(hb3.class);
        String str2 = null;
        if (hb3Var == null) {
            return null;
        }
        int v = hb3Var.v();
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
                i3 = hb3Var.l()[i];
            }
            ro7 ro7Var = bhg.b;
            ro7 ro7Var2 = bhg.a;
            if (ro7Var == null) {
                try {
                    ro7 ro7Var3 = new ro7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    bhg.b = ro7Var3;
                    ro7Var = ro7Var3;
                } catch (Exception unused2) {
                    bhg.b = ro7Var2;
                    ro7Var = ro7Var2;
                }
            }
            if (ro7Var != ro7Var2 && (method = ro7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = ro7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = ro7Var.c;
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
                str = hb3Var.c();
            } else {
                str = str2 + '/' + hb3Var.c();
            }
            return new StackTraceElement(str, hb3Var.m(), hb3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        wzh.b(obj);
        return a8f.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            oh0 oh0Var = this;
            wy2 wy2Var = oh0Var.completion;
            wy2Var.getClass();
            try {
                obj = oh0Var.invokeSuspend(obj);
                if (obj == sz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new bo9(th);
            }
            oh0Var.releaseIntercepted();
            if (wy2Var instanceof oh0) {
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
