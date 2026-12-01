package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class ag0 implements dy2, az2, Serializable {
    private final dy2 completion;

    public ag0(dy2 dy2Var) {
        this.completion = dy2Var;
    }

    public dy2 create(dy2 dy2Var) {
        dy2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override
    public az2 getCallerFrame() {
        dy2 dy2Var = this.completion;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    public final dy2 getCompletion() {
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
        ma3 ma3Var = (ma3) getClass().getAnnotation(ma3.class);
        String str2 = null;
        if (ma3Var == null) {
            return null;
        }
        int v = ma3Var.v();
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
                i3 = ma3Var.l()[i];
            }
            jk7 jk7Var = cld.b;
            jk7 jk7Var2 = cld.a;
            if (jk7Var == null) {
                try {
                    jk7 jk7Var3 = new jk7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    cld.b = jk7Var3;
                    jk7Var = jk7Var3;
                } catch (Exception unused2) {
                    cld.b = jk7Var2;
                    jk7Var = jk7Var2;
                }
            }
            if (jk7Var != jk7Var2 && (method = jk7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = jk7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = jk7Var.c;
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
                str = ma3Var.c();
            } else {
                str = str2 + '/' + ma3Var.c();
            }
            return new StackTraceElement(str, ma3Var.m(), ma3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        i3f.b(obj);
        return gec.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            ag0 ag0Var = this;
            dy2 dy2Var = ag0Var.completion;
            dy2Var.getClass();
            try {
                obj = ag0Var.invokeSuspend(obj);
                if (obj == zy2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new yi9(th);
            }
            ag0Var.releaseIntercepted();
            if (dy2Var instanceof ag0) {
                this = dy2Var;
            } else {
                dy2Var.resumeWith(obj);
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

    public dy2 create(Object obj, dy2 dy2Var) {
        dy2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
