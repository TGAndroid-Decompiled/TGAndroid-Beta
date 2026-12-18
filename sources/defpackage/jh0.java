package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class jh0 implements v03, s13, Serializable {
    private final v03 completion;

    public jh0(v03 v03Var) {
        this.completion = v03Var;
    }

    public v03 create(v03 v03Var) {
        v03Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override
    public s13 getCallerFrame() {
        v03 v03Var = this.completion;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    public final v03 getCompletion() {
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
        hd3 hd3Var = (hd3) getClass().getAnnotation(hd3.class);
        String str2 = null;
        if (hd3Var == null) {
            return null;
        }
        int v = hd3Var.v();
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
                i3 = hd3Var.l()[i];
            }
            ht7 ht7Var = c1e.b;
            ht7 ht7Var2 = c1e.a;
            if (ht7Var == null) {
                try {
                    ht7 ht7Var3 = new ht7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    c1e.b = ht7Var3;
                    ht7Var = ht7Var3;
                } catch (Exception unused2) {
                    c1e.b = ht7Var2;
                    ht7Var = ht7Var2;
                }
            }
            if (ht7Var != ht7Var2 && (method = ht7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = ht7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = ht7Var.c;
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
                str = hd3Var.c();
            } else {
                str = str2 + '/' + hd3Var.c();
            }
            return new StackTraceElement(str, hd3Var.m(), hd3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        wjf.b(obj);
        return fsc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            jh0 jh0Var = this;
            v03 v03Var = jh0Var.completion;
            v03Var.getClass();
            try {
                obj = jh0Var.invokeSuspend(obj);
                if (obj == r13.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new cu9(th);
            }
            jh0Var.releaseIntercepted();
            if (v03Var instanceof jh0) {
                this = v03Var;
            } else {
                v03Var.resumeWith(obj);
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

    public v03 create(Object obj, v03 v03Var) {
        v03Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
