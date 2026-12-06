package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
public abstract class vi5 {
    private static volatile Choreographer choreographer;

    static {
        Object il9Var;
        try {
            il9Var = new ui5(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            il9Var = new il9(th);
        }
        if (il9Var instanceof il9) {
            il9Var = null;
        }
        ui5 ui5Var = (ui5) il9Var;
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
