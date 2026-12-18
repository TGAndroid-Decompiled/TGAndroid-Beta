package defpackage;

import android.view.Choreographer;
public abstract class na9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new g12(runnable, (byte) 3));
    }
}
