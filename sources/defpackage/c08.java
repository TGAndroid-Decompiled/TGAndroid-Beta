package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class c08 implements OnBackAnimationCallback {
    public final vv4 a;
    public final vv4 b;
    public final tv4 c;
    public final tv4 d;

    public c08(vv4 vv4Var, vv4 vv4Var2, tv4 tv4Var, tv4 tv4Var2) {
        this.a = vv4Var;
        this.b = vv4Var2;
        this.c = tv4Var;
        this.d = tv4Var2;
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
