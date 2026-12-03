package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class hi5 {
    private static volatile Choreographer choreographer;

    static {
        Object rj9Var;
        try {
            rj9Var = new gi5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            rj9Var = new rj9(th);
        }
        if (rj9Var instanceof rj9) {
            rj9Var = null;
        }
        gi5 gi5Var = (gi5) rj9Var;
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
