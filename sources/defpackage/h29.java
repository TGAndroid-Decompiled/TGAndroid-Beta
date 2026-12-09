package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class h29 extends zz5 {
    public final goa e;
    public final k29 f;

    public h29(k29 k29Var, goa goaVar) {
        this.f = k29Var;
        this.e = goaVar;
    }

    public static TL_stars.SavedStarGift v(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof u25) {
            return ((u25) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, ig9 ig9Var) {
        super.a(recyclerView, ig9Var);
        ig9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ig9 ig9Var) {
        if (u(v(ig9Var))) {
            return zz5.m(15, 0);
        }
        return zz5.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        q29 q29Var;
        k29 k29Var = this.f;
        za zaVar = k29Var.f;
        if (k29Var.e != null && k29Var.h && u(v(ig9Var)) && u(v(ig9Var2))) {
            int b = ig9Var.b();
            int b2 = ig9Var2.b();
            int indexOf = k29Var.e.l.indexOf(v(ig9Var));
            int indexOf2 = k29Var.e.l.indexOf(v(ig9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = k29Var.d;
                j5b j5bVar = k29Var.e;
                goa goaVar = this.e;
                if (z) {
                    j5bVar.o(indexOf, indexOf2);
                    goaVar.e.o(k29Var.e.d);
                } else {
                    if (j5bVar.q == null) {
                        j5bVar.q = j5bVar.i();
                    }
                    j5bVar.o(indexOf, indexOf2);
                }
                zaVar.h3.j(b, b2);
                zaVar.h3.T();
                if (k29Var.d) {
                    HashMap hashMap = o29.a0;
                    goaVar.f(true);
                }
                e eVar = goaVar.a;
                if ((eVar instanceof ProfileActivity) && (q29Var = ((ProfileActivity) eVar).w0) != null) {
                    q29Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(ig9 ig9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.N0(false);
            }
            if (ig9Var != null) {
                ig9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        k29 k29Var = this.f;
        if (k29Var.h) {
            if (k29Var.e == this.e.d) {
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
    public final void r(ig9 ig9Var) {
    }
}
