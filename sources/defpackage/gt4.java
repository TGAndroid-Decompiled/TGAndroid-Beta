package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class gt4 extends r1f implements mvc, ma6, p4a, lu4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final iu4 d;
    public final ht4 e;

    public gt4(ht4 ht4Var) {
        this.e = ht4Var;
        Handler handler = new Handler();
        this.a = ht4Var;
        this.b = ht4Var;
        this.c = handler;
        this.d = new hu4();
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
    public final lvc f() {
        return this.e.f();
    }

    @Override
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override
    public final oa6 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
