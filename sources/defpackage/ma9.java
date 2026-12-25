package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ma9 extends g76 {
    public final dya e;
    public final pa9 f;

    public ma9(pa9 pa9Var, dya dyaVar) {
        this.f = pa9Var;
        this.e = dyaVar;
    }

    public static TL_stars.SavedStarGift v(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof u85) {
            return ((u85) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        super.a(recyclerView, vo9Var);
        vo9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        if (u(v(vo9Var))) {
            return g76.m(15, 0);
        }
        return g76.m(0, 0);
    }

    @Override
    public final boolean k() {
        return this.f.h;
    }

    @Override
    public final boolean l() {
        return this.f.h;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        wa9 wa9Var;
        pa9 pa9Var = this.f;
        za zaVar = pa9Var.f;
        if (pa9Var.e != null && pa9Var.h && u(v(vo9Var)) && u(v(vo9Var2))) {
            int b = vo9Var.b();
            int b2 = vo9Var2.b();
            int indexOf = pa9Var.e.l.indexOf(v(vo9Var));
            int indexOf2 = pa9Var.e.l.indexOf(v(vo9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = pa9Var.d;
                qfb qfbVar = pa9Var.e;
                dya dyaVar = this.e;
                if (z) {
                    qfbVar.o(indexOf, indexOf2);
                    dyaVar.e.o(pa9Var.e.d);
                } else {
                    if (qfbVar.q == null) {
                        qfbVar.q = qfbVar.i();
                    }
                    qfbVar.o(indexOf, indexOf2);
                }
                zaVar.j3.j(b, b2);
                zaVar.j3.T();
                if (pa9Var.d) {
                    HashMap hashMap = ta9.d0;
                    dyaVar.f(true);
                }
                e eVar = dyaVar.a;
                if ((eVar instanceof ProfileActivity) && (wa9Var = ((ProfileActivity) eVar).z0) != null) {
                    wa9Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(vo9 vo9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.P0(false);
            }
            if (vo9Var != null) {
                vo9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        pa9 pa9Var = this.f;
        if (pa9Var.h) {
            if (pa9Var.e == this.e.d) {
                if (savedStarGift == null || !savedStarGift.pinned_to_top) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void r(vo9 vo9Var) {
    }
}
