package defpackage;

import android.view.Choreographer;
public abstract class cy8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ls4(runnable, (byte) 2));
    }
}
