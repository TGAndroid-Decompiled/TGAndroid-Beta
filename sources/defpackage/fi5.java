package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class fi5 {
    private static volatile Choreographer choreographer;

    static {
        Object qj9Var;
        try {
            qj9Var = new ei5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            qj9Var = new qj9(th);
        }
        if (qj9Var instanceof qj9) {
            qj9Var = null;
        }
        ei5 ei5Var = (ei5) qj9Var;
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
