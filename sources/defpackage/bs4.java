package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class bs4 extends bue implements unc, f76, fz9, gt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final dt4 d;
    public final cs4 e;

    public bs4(cs4 cs4Var) {
        this.e = cs4Var;
        Handler handler = new Handler();
        this.a = cs4Var;
        this.b = cs4Var;
        this.c = handler;
        this.d = new ct4();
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
    public final tnc f() {
        return this.e.f();
    }

    @Override
    public final ap g() {
        return (ap) this.e.e.d;
    }

    @Override
    public final h76 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
