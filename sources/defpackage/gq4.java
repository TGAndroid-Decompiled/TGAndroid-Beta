package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class gq4 extends xpe implements jkc, k46, ew9, lr4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ir4 d;
    public final hq4 e;

    public gq4(hq4 hq4Var) {
        this.e = hq4Var;
        Handler handler = new Handler();
        this.a = hq4Var;
        this.b = hq4Var;
        this.c = handler;
        this.d = new hr4();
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
    public final ikc f() {
        return this.e.f();
    }

    @Override
    public final oo g() {
        return (oo) this.e.e.d;
    }

    @Override
    public final m46 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
