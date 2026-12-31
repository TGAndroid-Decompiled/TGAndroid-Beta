package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class px7 implements OnBackAnimationCallback {
    public final hu4 a;
    public final hu4 b;
    public final fu4 c;
    public final fu4 d;

    public px7(hu4 hu4Var, hu4 hu4Var2, fu4 fu4Var, fu4 fu4Var2) {
        this.a = hu4Var;
        this.b = hu4Var2;
        this.c = fu4Var;
        this.d = fu4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new af0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new af0(backEvent));
    }
}
