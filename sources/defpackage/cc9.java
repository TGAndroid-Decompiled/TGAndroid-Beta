package defpackage;

import android.view.Choreographer;
public abstract class cc9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new e22(runnable, (byte) 3));
    }
}
