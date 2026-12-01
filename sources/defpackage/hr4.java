package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class hr4 extends cte implements zmc, k66, py9, ms4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final js4 d;
    public final ir4 e;

    public hr4(ir4 ir4Var) {
        this.e = ir4Var;
        Handler handler = new Handler();
        this.a = ir4Var;
        this.b = ir4Var;
        this.c = handler;
        this.d = new is4();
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
    public final ymc f() {
        return this.e.f();
    }

    @Override
    public final no g() {
        return (no) this.e.e.d;
    }

    @Override
    public final m66 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
