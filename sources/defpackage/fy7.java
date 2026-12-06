package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class fy7 implements OnBackAnimationCallback {
    public final av4 a;
    public final av4 b;
    public final yu4 c;
    public final yu4 d;

    public fy7(av4 av4Var, av4 av4Var2, yu4 yu4Var, yu4 yu4Var2) {
        this.a = av4Var;
        this.b = av4Var2;
        this.c = yu4Var;
        this.d = yu4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new ke0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new ke0(backEvent));
    }
}
