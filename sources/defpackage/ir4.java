package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class ir4 extends bte implements vmc, l66, oy9, ns4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ks4 d;
    public final jr4 e;

    public ir4(jr4 jr4Var) {
        this.e = jr4Var;
        Handler handler = new Handler();
        this.a = jr4Var;
        this.b = jr4Var;
        this.c = handler;
        this.d = new js4();
    }

    @Override
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override
    public final boolean c() {
        Window window = this.e.getWindow();
        if (window != null && window.peekDecorView() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final umc f() {
        return this.e.f();
    }

    @Override
    public final no g() {
        return (no) this.e.e.d;
    }

    @Override
    public final n66 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
