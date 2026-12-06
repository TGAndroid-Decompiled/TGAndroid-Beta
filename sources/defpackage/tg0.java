package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class tg0 implements bz2, yz2, Serializable {
    private final bz2 completion;

    public tg0(bz2 bz2Var) {
        this.completion = bz2Var;
    }

    public bz2 create(bz2 bz2Var) {
        bz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public yz2 getCallerFrame() {
        bz2 bz2Var = this.completion;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    public final bz2 getCompletion() {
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
        kb3 kb3Var = (kb3) getClass().getAnnotation(kb3.class);
        String str2 = null;
        if (kb3Var == null) {
            return null;
        }
        int v = kb3Var.v();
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
                i3 = kb3Var.l()[i];
            }
            ul7 ul7Var = aod.b;
            ul7 ul7Var2 = aod.a;
            if (ul7Var == null) {
                try {
                    ul7 ul7Var3 = new ul7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    aod.b = ul7Var3;
                    ul7Var = ul7Var3;
                } catch (Exception unused2) {
                    aod.b = ul7Var2;
                    ul7Var = ul7Var2;
                }
            }
            if (ul7Var != ul7Var2 && (method = ul7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = ul7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = ul7Var.c;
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
                str = kb3Var.c();
            } else {
                str = str2 + '/' + kb3Var.c();
            }
            return new StackTraceElement(str, kb3Var.m(), kb3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        i6f.b(obj);
        return chc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            tg0 tg0Var = this;
            bz2 bz2Var = tg0Var.completion;
            bz2Var.getClass();
            try {
                obj = tg0Var.invokeSuspend(obj);
                if (obj == xz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new il9(th);
            }
            tg0Var.releaseIntercepted();
            if (bz2Var instanceof tg0) {
                this = bz2Var;
            } else {
                bz2Var.resumeWith(obj);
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

    public bz2 create(Object obj, bz2 bz2Var) {
        bz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
