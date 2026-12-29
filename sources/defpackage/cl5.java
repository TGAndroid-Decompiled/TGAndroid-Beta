package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class cl5 {
    private static volatile Choreographer choreographer;

    static {
        Object bo9Var;
        try {
            bo9Var = new bl5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            bo9Var = new bo9(th);
        }
        if (bo9Var instanceof bo9) {
            bo9Var = null;
        }
        bl5 bl5Var = (bl5) bo9Var;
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
