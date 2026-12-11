package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class qs4 extends gwe implements aqc, z86, j1a, wt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final tt4 d;
    public final rs4 e;

    public qs4(rs4 rs4Var) {
        this.e = rs4Var;
        Handler handler = new Handler();
        this.a = rs4Var;
        this.b = rs4Var;
        this.c = handler;
        this.d = new st4();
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
    public final zpc f() {
        return this.e.f();
    }

    @Override
    public final np g() {
        return (np) this.e.e.d;
    }

    @Override
    public final b96 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
