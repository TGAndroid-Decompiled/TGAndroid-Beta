package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class e78 implements OnBackAnimationCallback {
    public final a15 a;
    public final a15 b;
    public final y05 c;
    public final y05 d;

    public e78(a15 a15Var, a15 a15Var2, y05 y05Var, y05 y05Var2) {
        this.a = a15Var;
        this.b = a15Var2;
        this.c = y05Var;
        this.d = y05Var2;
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
