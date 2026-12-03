package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class as4 extends aue implements tnc, e76, ez9, ft4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ct4 d;
    public final bs4 e;

    public as4(bs4 bs4Var) {
        this.e = bs4Var;
        Handler handler = new Handler();
        this.a = bs4Var;
        this.b = bs4Var;
        this.c = handler;
        this.d = new bt4();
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
    public final snc f() {
        return this.e.f();
    }

    @Override
    public final ap g() {
        return (ap) this.e.e.d;
    }

    @Override
    public final g76 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
