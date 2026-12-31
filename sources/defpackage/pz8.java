package defpackage;

import android.view.Choreographer;
public abstract class pz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new zy1(runnable, (byte) 3));
    }
}
