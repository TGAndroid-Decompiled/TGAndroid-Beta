package defpackage;

import android.view.Choreographer;
public abstract class d39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new c02(runnable, (byte) 3));
    }
}
