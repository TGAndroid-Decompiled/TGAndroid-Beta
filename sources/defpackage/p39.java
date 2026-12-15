package defpackage;

import android.view.Choreographer;
public abstract class p39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new fv4(runnable, (byte) 2));
    }
}
