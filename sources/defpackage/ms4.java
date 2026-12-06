package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class ms4 extends vve implements qpc, u76, x0a, tt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final qt4 d;
    public final ns4 e;

    public ms4(ns4 ns4Var) {
        this.e = ns4Var;
        Handler handler = new Handler();
        this.a = ns4Var;
        this.b = ns4Var;
        this.c = handler;
        this.d = new pt4();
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
    public final ppc f() {
        return this.e.f();
    }

    @Override
    public final gp g() {
        return (gp) this.e.e.d;
    }

    @Override
    public final w76 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
