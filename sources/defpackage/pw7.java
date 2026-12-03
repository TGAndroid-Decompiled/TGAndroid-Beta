package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class pw7 implements OnBackAnimationCallback {
    public final nu4 a;
    public final nu4 b;
    public final lu4 c;
    public final lu4 d;

    public pw7(nu4 nu4Var, nu4 nu4Var2, lu4 lu4Var, lu4 lu4Var2) {
        this.a = nu4Var;
        this.b = nu4Var2;
        this.c = lu4Var;
        this.d = lu4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new fe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new fe0(backEvent));
    }
}
