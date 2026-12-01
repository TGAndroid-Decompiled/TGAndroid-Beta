package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class lh5 {
    private static volatile Choreographer choreographer;

    static {
        Object yi9Var;
        try {
            yi9Var = new kh5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            yi9Var = new yi9(th);
        }
        if (yi9Var instanceof yi9) {
            yi9Var = null;
        }
        kh5 kh5Var = (kh5) yi9Var;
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
