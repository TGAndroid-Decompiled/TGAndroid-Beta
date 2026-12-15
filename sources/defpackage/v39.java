package defpackage;

import android.view.Choreographer;
public abstract class v39 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new kv4(runnable, (byte) 2));
    }
}
