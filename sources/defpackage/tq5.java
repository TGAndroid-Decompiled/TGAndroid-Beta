package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class tq5 {
    private static volatile Choreographer choreographer;

    static {
        Object tu9Var;
        try {
            tu9Var = new sq5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            tu9Var = new tu9(th);
        }
        if (tu9Var instanceof tu9) {
            tu9Var = null;
        }
        sq5 sq5Var = (sq5) tu9Var;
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
