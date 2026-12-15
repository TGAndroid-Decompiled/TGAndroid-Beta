package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class d39 extends w06 {
    public final mpa e;
    public final g39 f;

    public d39(g39 g39Var, mpa mpaVar) {
        this.f = g39Var;
        this.e = mpaVar;
    }

    public static TL_stars.SavedStarGift v(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof k35) {
            return ((k35) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        super.a(recyclerView, fh9Var);
        fh9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        if (u(v(fh9Var))) {
            return w06.m(15, 0);
        }
        return w06.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        m39 m39Var;
        g39 g39Var = this.f;
        za zaVar = g39Var.f;
        if (g39Var.e != null && g39Var.h && u(v(fh9Var)) && u(v(fh9Var2))) {
            int b = fh9Var.b();
            int b2 = fh9Var2.b();
            int indexOf = g39Var.e.l.indexOf(v(fh9Var));
            int indexOf2 = g39Var.e.l.indexOf(v(fh9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = g39Var.d;
                v6b v6bVar = g39Var.e;
                mpa mpaVar = this.e;
                if (z) {
                    v6bVar.o(indexOf, indexOf2);
                    mpaVar.e.o(g39Var.e.d);
                } else {
                    if (v6bVar.q == null) {
                        v6bVar.q = v6bVar.i();
                    }
                    v6bVar.o(indexOf, indexOf2);
                }
                zaVar.h3.j(b, b2);
                zaVar.h3.T();
                if (g39Var.d) {
                    HashMap hashMap = k39.a0;
                    mpaVar.f(true);
                }
                e eVar = mpaVar.a;
                if ((eVar instanceof ProfileActivity) && (m39Var = ((ProfileActivity) eVar).w0) != null) {
                    m39Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(fh9 fh9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.O0(false);
            }
            if (fh9Var != null) {
                fh9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        g39 g39Var = this.f;
        if (g39Var.h) {
            if (g39Var.e == this.e.d) {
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
    public final void r(fh9 fh9Var) {
    }
}
