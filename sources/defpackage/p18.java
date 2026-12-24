package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class p18 implements OnBackAnimationCallback {
    public final aw4 a;
    public final aw4 b;
    public final yv4 c;
    public final yv4 d;

    public p18(aw4 aw4Var, aw4 aw4Var2, yv4 yv4Var, yv4 yv4Var2) {
        this.a = aw4Var;
        this.b = aw4Var2;
        this.c = yv4Var;
        this.d = yv4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new qe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new qe0(backEvent));
    }
}
