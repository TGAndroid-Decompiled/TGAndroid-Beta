package defpackage;

import android.view.Choreographer;
public abstract class f19 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ku4(runnable, (byte) 2));
    }
}
