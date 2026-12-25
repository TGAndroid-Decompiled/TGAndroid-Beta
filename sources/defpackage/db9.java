package defpackage;

import android.view.Choreographer;
public abstract class db9 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new c22(runnable, (byte) 3));
    }
}
