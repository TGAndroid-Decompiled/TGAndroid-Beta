package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class dw8 extends jv5 {
    public final pia e;
    public final gw8 f;

    public dw8(gw8 gw8Var, pia piaVar) {
        this.f = gw8Var;
        this.e = piaVar;
    }

    public static TL_stars.SavedStarGift v(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof py4) {
            return ((py4) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, na9 na9Var) {
        super.a(recyclerView, na9Var);
        na9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, na9 na9Var) {
        if (u(v(na9Var))) {
            return jv5.m(15, 0);
        }
        return jv5.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        mw8 mw8Var;
        gw8 gw8Var = this.f;
        va vaVar = gw8Var.f;
        if (gw8Var.e != null && gw8Var.h && u(v(na9Var)) && u(v(na9Var2))) {
            int b = na9Var.b();
            int b2 = na9Var2.b();
            int indexOf = gw8Var.e.l.indexOf(v(na9Var));
            int indexOf2 = gw8Var.e.l.indexOf(v(na9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = gw8Var.d;
                nza nzaVar = gw8Var.e;
                pia piaVar = this.e;
                if (z) {
                    nzaVar.n(indexOf, indexOf2);
                    piaVar.e.n(gw8Var.e.d);
                } else {
                    if (nzaVar.q == null) {
                        nzaVar.q = nzaVar.i();
                    }
                    nzaVar.n(indexOf, indexOf2);
                }
                vaVar.g3.j(b, b2);
                vaVar.g3.T();
                if (gw8Var.d) {
                    HashMap hashMap = kw8.V;
                    piaVar.f(true);
                }
                e S = LaunchActivity.S();
                if ((S instanceof ProfileActivity) && (mw8Var = ((ProfileActivity) S).w0) != null) {
                    mw8Var.a();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(na9 na9Var, int i) {
        gw8 gw8Var = this.f;
        if (i == 0) {
            nza nzaVar = gw8Var.e;
            if (nzaVar != null) {
                ArrayList arrayList = nzaVar.q;
                if (arrayList != null) {
                    ArrayList i2 = nzaVar.i();
                    if (arrayList.size() == i2.size()) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            if (arrayList.get(i3) == i2.get(i3)) {
                            }
                        }
                    }
                    nzaVar.p();
                    nzaVar.q = null;
                    return;
                }
                nzaVar.q = null;
                return;
            }
            return;
        }
        va vaVar = gw8Var.f;
        if (vaVar != null) {
            vaVar.L0(false);
        }
        if (na9Var != null) {
            na9Var.a.setPressed(true);
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        gw8 gw8Var = this.f;
        if (gw8Var.h) {
            if (gw8Var.e == this.e.d) {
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
    public final void r(na9 na9Var) {
    }
}
