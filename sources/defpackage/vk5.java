package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class vk5 {
    private static volatile Choreographer choreographer;

    static {
        Object an9Var;
        try {
            an9Var = new uk5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            an9Var = new an9(th);
        }
        if (an9Var instanceof an9) {
            an9Var = null;
        }
        uk5 uk5Var = (uk5) an9Var;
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
