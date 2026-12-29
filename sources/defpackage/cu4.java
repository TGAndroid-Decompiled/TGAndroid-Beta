package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class cu4 extends rph implements oif, ha6, v3a, gv4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final dv4 d;
    public final du4 e;

    public cu4(du4 du4Var) {
        this.e = du4Var;
        Handler handler = new Handler();
        this.a = du4Var;
        this.b = du4Var;
        this.c = handler;
        this.d = new cv4();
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
    public final nif f() {
        return this.e.f();
    }

    @Override
    public final aq g() {
        return (aq) this.e.e.d;
    }

    @Override
    public final ja6 m() {
        return this.e.O;
    }

    @Override
    public final void a() {
    }
}
