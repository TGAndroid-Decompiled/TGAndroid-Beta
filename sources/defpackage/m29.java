package defpackage;

import android.view.Choreographer;
public abstract class m29 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ru4(runnable, (byte) 2));
    }
}
