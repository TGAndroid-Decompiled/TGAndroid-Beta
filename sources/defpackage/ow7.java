package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class ow7 implements OnBackAnimationCallback {
    public final lu4 a;
    public final lu4 b;
    public final ju4 c;
    public final ju4 d;

    public ow7(lu4 lu4Var, lu4 lu4Var2, ju4 ju4Var, ju4 ju4Var2) {
        this.a = lu4Var;
        this.b = lu4Var2;
        this.c = ju4Var;
        this.d = ju4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new ee0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new ee0(backEvent));
    }
}
