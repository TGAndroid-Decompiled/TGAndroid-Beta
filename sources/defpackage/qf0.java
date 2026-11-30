package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class qf0 implements ix2, fy2, Serializable {
    private final ix2 completion;

    public qf0(ix2 ix2Var) {
        this.completion = ix2Var;
    }

    public ix2 create(ix2 ix2Var) {
        ix2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public fy2 getCallerFrame() {
        ix2 ix2Var = this.completion;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    public final ix2 getCompletion() {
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
        p93 p93Var = (p93) getClass().getAnnotation(p93.class);
        String str2 = null;
        if (p93Var == null) {
            return null;
        }
        int v = p93Var.v();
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
                i3 = p93Var.l()[i];
            }
            gi7 gi7Var = jid.b;
            gi7 gi7Var2 = jid.a;
            if (gi7Var == null) {
                try {
                    gi7 gi7Var3 = new gi7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    jid.b = gi7Var3;
                    gi7Var = gi7Var3;
                } catch (Exception unused2) {
                    jid.b = gi7Var2;
                    gi7Var = gi7Var2;
                }
            }
            if (gi7Var != gi7Var2 && (method = gi7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = gi7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = gi7Var.c;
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
                str = p93Var.c();
            } else {
                str = str2 + '/' + p93Var.c();
            }
            return new StackTraceElement(str, p93Var.m(), p93Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        k0f.b(obj);
        return xbc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            qf0 qf0Var = this;
            ix2 ix2Var = qf0Var.completion;
            ix2Var.getClass();
            try {
                obj = qf0Var.invokeSuspend(obj);
                if (obj == ey2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new qg9(th);
            }
            qf0Var.releaseIntercepted();
            if (ix2Var instanceof qf0) {
                this = ix2Var;
            } else {
                ix2Var.resumeWith(obj);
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

    public ix2 create(Object obj, ix2 ix2Var) {
        ix2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
