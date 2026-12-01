package defpackage;

import android.view.Choreographer;
public abstract class fz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new it4(runnable, (byte) 2));
    }
}
