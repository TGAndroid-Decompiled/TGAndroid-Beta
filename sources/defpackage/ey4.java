package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class ey4 extends paf implements m3d, kg6, yaa, jz4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final gz4 d;
    public final fy4 e;

    public ey4(fy4 fy4Var) {
        this.e = fy4Var;
        Handler handler = new Handler();
        this.a = fy4Var;
        this.b = fy4Var;
        this.c = handler;
        this.d = new fz4();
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
    public final l3d f() {
        return this.e.f();
    }

    @Override
    public final pq g() {
        return (pq) this.e.e.d;
    }

    @Override
    public final mg6 m() {
        return this.e.O;
    }

    @Override
    public final void a() {
    }
}
