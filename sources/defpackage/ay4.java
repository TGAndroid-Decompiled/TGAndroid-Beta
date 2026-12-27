package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
public final class ay4 extends evg implements doe, fg6, qba, fz4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final cz4 d;
    public final by4 e;

    public ay4(by4 by4Var) {
        this.e = by4Var;
        Handler handler = new Handler();
        this.a = by4Var;
        this.b = by4Var;
        this.c = handler;
        this.d = new bz4();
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
    public final coe f() {
        return this.e.f();
    }

    @Override
    public final nq g() {
        return (nq) this.e.e.d;
    }

    @Override
    public final hg6 m() {
        return this.e.O;
    }

    @Override
    public final void a() {
    }
}
