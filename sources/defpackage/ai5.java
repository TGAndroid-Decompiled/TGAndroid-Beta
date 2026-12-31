package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class ai5 {
    private static volatile Choreographer choreographer;

    static {
        Object oi9Var;
        try {
            oi9Var = new zh5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            oi9Var = new oi9(th);
        }
        if (oi9Var instanceof oi9) {
            oi9Var = null;
        }
        zh5 zh5Var = (zh5) oi9Var;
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
