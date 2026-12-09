package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class ss4 extends owe implements kqc, b96, s1a, yt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final vt4 d;
    public final ts4 e;

    public ss4(ts4 ts4Var) {
        this.e = ts4Var;
        Handler handler = new Handler();
        this.a = ts4Var;
        this.b = ts4Var;
        this.c = handler;
        this.d = new ut4();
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
    public final jqc f() {
        return this.e.f();
    }

    @Override
    public final np g() {
        return (np) this.e.e.d;
    }

    @Override
    public final d96 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
