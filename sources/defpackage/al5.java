package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class al5 {
    private static volatile Choreographer choreographer;

    static {
        Object im9Var;
        try {
            im9Var = new zk5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            im9Var = new im9(th);
        }
        if (im9Var instanceof im9) {
            im9Var = null;
        }
        zk5 zk5Var = (zk5) im9Var;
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
