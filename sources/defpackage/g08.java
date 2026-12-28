package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class g08 implements OnBackAnimationCallback {
    public final ww4 a;
    public final ww4 b;
    public final uw4 c;
    public final uw4 d;

    public g08(ww4 ww4Var, ww4 ww4Var2, uw4 uw4Var, uw4 uw4Var2) {
        this.a = ww4Var;
        this.b = ww4Var2;
        this.c = uw4Var;
        this.d = uw4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new gf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new gf0(backEvent));
    }
}
