package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class ft4 extends mye implements bsc, x96, s2a, lu4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final iu4 d;
    public final gt4 e;

    public ft4(gt4 gt4Var) {
        this.e = gt4Var;
        Handler handler = new Handler();
        this.a = gt4Var;
        this.b = gt4Var;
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
    public final asc f() {
        return this.e.f();
    }

    @Override
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override
    public final z96 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
