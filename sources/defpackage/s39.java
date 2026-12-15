package defpackage;

import android.view.Choreographer;
public abstract class s39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new hv4(runnable, (byte) 2));
    }
}
