package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class fg5 {
    private static volatile Choreographer choreographer;

    static {
        Object ah9Var;
        try {
            ah9Var = new eg5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            ah9Var = new ah9(th);
        }
        if (ah9Var instanceof ah9) {
            ah9Var = null;
        }
        eg5 eg5Var = (eg5) ah9Var;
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
