package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class qp5 {
    private static volatile Choreographer choreographer;

    static {
        Object cu9Var;
        try {
            cu9Var = new pp5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            cu9Var = new cu9(th);
        }
        if (cu9Var instanceof cu9) {
            cu9Var = null;
        }
        pp5 pp5Var = (pp5) cu9Var;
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
