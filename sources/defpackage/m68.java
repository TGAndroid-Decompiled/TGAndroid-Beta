package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class m68 implements OnBackAnimationCallback {
    public final xz4 a;
    public final xz4 b;
    public final vz4 c;
    public final vz4 d;

    public m68(xz4 xz4Var, xz4 xz4Var2, vz4 vz4Var, vz4 vz4Var2) {
        this.a = xz4Var;
        this.b = xz4Var2;
        this.c = vz4Var;
        this.d = vz4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new bf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new bf0(backEvent));
    }
}
