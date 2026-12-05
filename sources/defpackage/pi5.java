package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class pi5 {
    private static volatile Choreographer choreographer;

    static {
        Object xk9Var;
        try {
            xk9Var = new oi5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            xk9Var = new xk9(th);
        }
        if (xk9Var instanceof xk9) {
            xk9Var = null;
        }
        oi5 oi5Var = (oi5) xk9Var;
    }

    public static final Handler a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            invoke.getClass();
            return (Handler) invoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
