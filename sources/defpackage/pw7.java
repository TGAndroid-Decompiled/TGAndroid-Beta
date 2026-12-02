package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class pw7 implements OnBackAnimationCallback {
    public final mu4 a;
    public final mu4 b;
    public final ku4 c;
    public final ku4 d;

    public pw7(mu4 mu4Var, mu4 mu4Var2, ku4 ku4Var, ku4 ku4Var2) {
        this.a = mu4Var;
        this.b = mu4Var2;
        this.c = ku4Var;
        this.d = ku4Var2;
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
