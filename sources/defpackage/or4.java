package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class or4 extends cyh implements sqf, w66, xx9, ss4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ps4 d;
    public final pr4 e;

    public or4(pr4 pr4Var) {
        this.e = pr4Var;
        Handler handler = new Handler();
        this.a = pr4Var;
        this.b = pr4Var;
        this.c = handler;
        this.d = new os4();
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
    public final rqf f() {
        return this.e.f();
    }

    @Override
    public final cq g() {
        return (cq) this.e.e.d;
    }

    @Override
    public final y66 m() {
        return this.e.O;
    }

    @Override
    public final void a() {
    }
}
