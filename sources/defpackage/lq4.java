package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class lq4 extends oqe implements vkc, f56, ow9, qr4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final nr4 d;
    public final mq4 e;

    public lq4(mq4 mq4Var) {
        this.e = mq4Var;
        Handler handler = new Handler();
        this.a = mq4Var;
        this.b = mq4Var;
        this.c = handler;
        this.d = new mr4();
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
    public final ukc f() {
        return this.e.f();
    }

    @Override
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override
    public final h56 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
