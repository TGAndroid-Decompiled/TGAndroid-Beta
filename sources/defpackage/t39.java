package defpackage;

import android.view.Choreographer;
public abstract class t39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new iv4(runnable, (byte) 2));
    }
}
