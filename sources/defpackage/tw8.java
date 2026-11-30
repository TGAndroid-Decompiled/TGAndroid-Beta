package defpackage;

import android.view.Choreographer;
public abstract class tw8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new gs4(runnable, (byte) 2));
    }
}
