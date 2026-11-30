package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class kf5 {
    private static volatile Choreographer choreographer;

    static {
        Object qg9Var;
        try {
            qg9Var = new jf5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            qg9Var = new qg9(th);
        }
        if (qg9Var instanceof qg9) {
            qg9Var = null;
        }
        jf5 jf5Var = (jf5) qg9Var;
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
