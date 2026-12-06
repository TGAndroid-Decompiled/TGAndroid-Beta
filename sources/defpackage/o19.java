package defpackage;

import android.view.Choreographer;
public abstract class o19 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ou4(runnable, (byte) 2));
    }
}
