package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class u49 extends j16 {
    public final mra e;
    public final x49 f;

    public u49(x49 x49Var, mra mraVar) {
        this.f = x49Var;
        this.e = mraVar;
    }

    public static TL_stars.SavedStarGift v(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof u35) {
            return ((u35) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        super.a(recyclerView, cj9Var);
        cj9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        if (u(v(cj9Var))) {
            return j16.m(15, 0);
        }
        return j16.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        e59 e59Var;
        x49 x49Var = this.f;
        za zaVar = x49Var.f;
        if (x49Var.e != null && x49Var.h && u(v(cj9Var)) && u(v(cj9Var2))) {
            int b = cj9Var.b();
            int b2 = cj9Var2.b();
            int indexOf = x49Var.e.l.indexOf(v(cj9Var));
            int indexOf2 = x49Var.e.l.indexOf(v(cj9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = x49Var.d;
                r8b r8bVar = x49Var.e;
                mra mraVar = this.e;
                if (z) {
                    r8bVar.o(indexOf, indexOf2);
                    mraVar.e.o(x49Var.e.d);
                } else {
                    if (r8bVar.q == null) {
                        r8bVar.q = r8bVar.i();
                    }
                    r8bVar.o(indexOf, indexOf2);
                }
                zaVar.g3.j(b, b2);
                zaVar.g3.T();
                if (x49Var.d) {
                    HashMap hashMap = b59.a0;
                    mraVar.f(true);
                }
                e eVar = mraVar.a;
                if ((eVar instanceof ProfileActivity) && (e59Var = ((ProfileActivity) eVar).w0) != null) {
                    e59Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(cj9 cj9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.P0(false);
            }
            if (cj9Var != null) {
                cj9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        x49 x49Var = this.f;
        if (x49Var.h) {
            if (x49Var.e == this.e.d) {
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
    public final void r(cj9 cj9Var) {
    }
}
