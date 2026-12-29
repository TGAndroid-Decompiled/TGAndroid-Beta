package defpackage;

import android.view.Choreographer;
public abstract class v49 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new d02(runnable, (byte) 3));
    }
}
