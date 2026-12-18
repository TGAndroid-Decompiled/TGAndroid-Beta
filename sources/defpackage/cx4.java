package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class cx4 extends i9f implements n2d, ef6, kaa, hy4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ey4 d;
    public final dx4 e;

    public cx4(dx4 dx4Var) {
        this.e = dx4Var;
        Handler handler = new Handler();
        this.a = dx4Var;
        this.b = dx4Var;
        this.c = handler;
        this.d = new dy4();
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
    public final m2d f() {
        return this.e.f();
    }

    @Override
    public final pp g() {
        return (pp) this.e.e.d;
    }

    @Override
    public final gf6 m() {
        return this.e.O;
    }

    @Override
    public final void a() {
    }
}
