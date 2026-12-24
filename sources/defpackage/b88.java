package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class b88 implements OnBackAnimationCallback {
    public final c15 a;
    public final c15 b;
    public final a15 c;
    public final a15 d;

    public b88(c15 c15Var, c15 c15Var2, a15 a15Var, a15 a15Var2) {
        this.a = c15Var;
        this.b = c15Var2;
        this.c = a15Var;
        this.d = a15Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new bg0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new bg0(backEvent));
    }
}
