package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class rh3 implements a07 {
    public static rh3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public rh3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new c1c(this);
    }

    public static rh3 c() {
        rh3 rh3Var = h;
        if (rh3Var == null) {
            rh3 rh3Var2 = new rh3();
            h = rh3Var2;
            return rh3Var2;
        }
        return rh3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    @Override
    public final void a(jw8 jw8Var) {
        a07 a07Var = (a07) this.f;
        if (a07Var != null) {
            a07Var.a(jw8Var);
            jw8Var = ((a07) this.f).k();
        }
        ((ej2) this.c).a(jw8Var);
    }

    public final hv8 b() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            hv8 hv8Var = (hv8) arrayList.get(i);
            if (hv8Var.g()) {
                return hv8Var;
            }
        }
        return null;
    }

    public final void d() {
        ((c1c) this.e).j();
    }

    public final void f(nj0 nj0Var) {
        a07 a07Var;
        a07 h2 = nj0Var.h();
        if (h2 != null && h2 != (a07Var = (a07) this.f)) {
            if (a07Var == null) {
                this.f = h2;
                this.e = nj0Var;
                h2.a((jw8) ((ej2) this.c).e);
                return;
            }
            throw new cd4(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(hv8 hv8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(hv8Var);
        c1c c1cVar = (c1c) this.e;
        if (hv8Var == c1cVar.e) {
            c1cVar.e = null;
        }
        if (hv8Var == c1cVar.f) {
            iv8 iv8Var = c1cVar.g;
            View view = c1cVar.h;
            c1cVar.f = null;
            c1cVar.g = null;
            c1cVar.h = null;
            f1c f1cVar = c1cVar.c;
            if (f1cVar != null) {
                f1cVar.a(null, null);
            }
            if (iv8Var != null) {
                SurfaceTexture surfaceTexture = iv8Var.a;
                iv8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                hv8Var.a.G(view);
            }
            LaunchActivity launchActivity = c1cVar.b;
            if (launchActivity != null && c1cVar.i && an.J1(launchActivity)) {
                c1cVar.b.moveTaskToBack(false);
            }
            c1cVar.i = false;
            bf6 bf6Var = c1cVar.d;
            if (bf6Var != null) {
                bf6Var.b(false);
            }
        }
        d();
    }

    public final hv8 h(ev8 ev8Var) {
        hv8 hv8Var = new hv8(this, ev8Var);
        ((ArrayList) this.c).add(hv8Var);
        e("register " + ev8Var);
        d();
        return hv8Var;
    }

    @Override
    public final jw8 k() {
        a07 a07Var = (a07) this.f;
        if (a07Var != null) {
            return a07Var.k();
        }
        return (jw8) ((ej2) this.c).e;
    }

    @Override
    public final long o() {
        if (this.a) {
            return ((ej2) this.c).o();
        }
        a07 a07Var = (a07) this.f;
        a07Var.getClass();
        return a07Var.o();
    }

    @Override
    public final boolean q() {
        if (this.a) {
            return false;
        }
        a07 a07Var = (a07) this.f;
        a07Var.getClass();
        return a07Var.q();
    }

    public rh3(de4 de4Var, y0c y0cVar) {
        this.d = de4Var;
        ?? obj = new Object();
        obj.d = y0cVar;
        obj.e = jw8.d;
        this.c = obj;
        this.a = true;
    }
}
