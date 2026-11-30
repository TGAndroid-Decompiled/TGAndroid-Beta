package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class qf0 implements kx2, hy2, Serializable {
    private final kx2 completion;

    public qf0(kx2 kx2Var) {
        this.completion = kx2Var;
    }

    public kx2 create(kx2 kx2Var) {
        kx2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override
    public hy2 getCallerFrame() {
        kx2 kx2Var = this.completion;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }

    public final kx2 getCompletion() {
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
        s93 s93Var = (s93) getClass().getAnnotation(s93.class);
        String str2 = null;
        if (s93Var == null) {
            return null;
        }
        int v = s93Var.v();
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
                i3 = s93Var.l()[i];
            }
            jj7 jj7Var = ckd.b;
            jj7 jj7Var2 = ckd.a;
            if (jj7Var == null) {
                try {
                    jj7 jj7Var3 = new jj7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    ckd.b = jj7Var3;
                    jj7Var = jj7Var3;
                } catch (Exception unused2) {
                    ckd.b = jj7Var2;
                    jj7Var = jj7Var2;
                }
            }
            if (jj7Var != jj7Var2 && (method = jj7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = jj7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = jj7Var.c;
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
                str = s93Var.c();
            } else {
                str = str2 + '/' + s93Var.c();
            }
            return new StackTraceElement(str, s93Var.m(), s93Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        e2f.b(obj);
        return edc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            qf0 qf0Var = this;
            kx2 kx2Var = qf0Var.completion;
            kx2Var.getClass();
            try {
                obj = qf0Var.invokeSuspend(obj);
                if (obj == gy2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new xh9(th);
            }
            qf0Var.releaseIntercepted();
            if (kx2Var instanceof qf0) {
                this = kx2Var;
            } else {
                kx2Var.resumeWith(obj);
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

    public kx2 create(Object obj, kx2 kx2Var) {
        kx2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
