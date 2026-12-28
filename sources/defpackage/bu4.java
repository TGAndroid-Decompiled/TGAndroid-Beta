package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class bu4 extends amh implements ref, da6, a2a, fv4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final cv4 d;
    public final cu4 e;

    public bu4(cu4 cu4Var) {
        this.e = cu4Var;
        Handler handler = new Handler();
        this.a = cu4Var;
        this.b = cu4Var;
        this.c = handler;
        this.d = new bv4();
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
    public final qef f() {
        return this.e.f();
    }

    @Override
    public final aq g() {
        return (aq) this.e.e.d;
    }

    @Override
    public final fa6 m() {
        return this.e.O;
    }

    @Override
    public final void a() {
    }
}
