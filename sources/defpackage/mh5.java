package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class mh5 {
    private static volatile Choreographer choreographer;

    static {
        Object bj9Var;
        try {
            bj9Var = new lh5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            bj9Var = new bj9(th);
        }
        if (bj9Var instanceof bj9) {
            bj9Var = null;
        }
        lh5 lh5Var = (lh5) bj9Var;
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
