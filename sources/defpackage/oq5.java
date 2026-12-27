package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class oq5 {
    private static volatile Choreographer choreographer;

    static {
        Object ov9Var;
        try {
            ov9Var = new nq5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            ov9Var = new ov9(th);
        }
        if (ov9Var instanceof ov9) {
            ov9Var = null;
        }
        nq5 nq5Var = (nq5) ov9Var;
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
