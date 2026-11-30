package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class mt7 implements OnBackAnimationCallback {
    public final rs4 a;
    public final rs4 b;
    public final ps4 c;
    public final ps4 d;

    public mt7(rs4 rs4Var, rs4 rs4Var2, ps4 ps4Var, ps4 ps4Var2) {
        this.a = rs4Var;
        this.b = rs4Var2;
        this.c = ps4Var;
        this.d = ps4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new hd0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new hd0(backEvent));
    }
}
