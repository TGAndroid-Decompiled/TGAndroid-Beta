package defpackage;

import android.view.Choreographer;
public abstract class cz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ht4(runnable, (byte) 2));
    }
}
