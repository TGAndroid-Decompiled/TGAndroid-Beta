package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class og5 {
    private static volatile Choreographer choreographer;

    static {
        Object xh9Var;
        try {
            xh9Var = new ng5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            xh9Var = new xh9(th);
        }
        if (xh9Var instanceof xh9) {
            xh9Var = null;
        }
        ng5 ng5Var = (ng5) xh9Var;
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
