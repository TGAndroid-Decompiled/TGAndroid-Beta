package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class gy4 extends vbf implements x4d, ng6, yba, lz4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final iz4 d;
    public final hy4 e;

    public gy4(hy4 hy4Var) {
        this.e = hy4Var;
        Handler handler = new Handler();
        this.a = hy4Var;
        this.b = hy4Var;
        this.c = handler;
        this.d = new hz4();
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
    public final w4d f() {
        return this.e.f();
    }

    @Override
    public final pq g() {
        return (pq) this.e.e.d;
    }

    @Override
    public final pg6 m() {
        return this.e.O;
    }

    @Override
    public final void a() {
    }
}
