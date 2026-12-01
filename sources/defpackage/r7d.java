package defpackage;

import android.view.WindowInsets;
public class r7d extends u7d {
    public final WindowInsets.Builder c;

    public r7d(e8d e8dVar) {
        super(e8dVar);
        WindowInsets.Builder h;
        WindowInsets g = e8dVar.g();
        if (g != null) {
            h = jl1.i(g);
        } else {
            h = jl1.h();
        }
        this.c = h;
    }

    @Override
    public e8d b() {
        a();
        e8d h = e8d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(lt5 lt5Var) {
        this.c.setMandatorySystemGestureInsets(lt5Var.d());
    }

    @Override
    public void e(lt5 lt5Var) {
        this.c.setStableInsets(lt5Var.d());
    }

    @Override
    public void f(lt5 lt5Var) {
        this.c.setSystemGestureInsets(lt5Var.d());
    }

    @Override
    public void g(lt5 lt5Var) {
        this.c.setSystemWindowInsets(lt5Var.d());
    }

    @Override
    public void h(lt5 lt5Var) {
        this.c.setTappableElementInsets(lt5Var.d());
    }

    public r7d() {
        this.c = jl1.h();
    }
}
