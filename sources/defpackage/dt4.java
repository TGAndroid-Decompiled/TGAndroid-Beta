package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class dt4 extends cye implements trc, v96, p2a, ju4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final gu4 d;
    public final et4 e;

    public dt4(et4 et4Var) {
        this.e = et4Var;
        Handler handler = new Handler();
        this.a = et4Var;
        this.b = et4Var;
        this.c = handler;
        this.d = new fu4();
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
    public final src f() {
        return this.e.f();
    }

    @Override
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override
    public final x96 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
