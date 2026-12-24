package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class jl5 {
    private static volatile Choreographer choreographer;

    static {
        Object ap9Var;
        try {
            ap9Var = new il5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            ap9Var = new ap9(th);
        }
        if (ap9Var instanceof ap9) {
            ap9Var = null;
        }
        il5 il5Var = (il5) ap9Var;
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
