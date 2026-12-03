package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class cs4 extends aue implements unc, g76, fz9, ht4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final et4 d;
    public final ds4 e;

    public cs4(ds4 ds4Var) {
        this.e = ds4Var;
        Handler handler = new Handler();
        this.a = ds4Var;
        this.b = ds4Var;
        this.c = handler;
        this.d = new dt4();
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
    public final tnc f() {
        return this.e.f();
    }

    @Override
    public final bp g() {
        return (bp) this.e.e.d;
    }

    @Override
    public final i76 m() {
        return this.e.L;
    }

    @Override
    public final void a() {
    }
}
