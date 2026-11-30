package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class mx8 extends mw5 {
    public final wja e;
    public final px8 f;

    public mx8(px8 px8Var, wja wjaVar) {
        this.f = px8Var;
        this.e = wjaVar;
    }

    public static TL_stars.SavedStarGift v(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof kz4) {
            return ((kz4) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        super.a(recyclerView, ub9Var);
        ub9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        if (u(v(ub9Var))) {
            return mw5.m(15, 0);
        }
        return mw5.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        vx8 vx8Var;
        px8 px8Var = this.f;
        wa waVar = px8Var.f;
        if (px8Var.e != null && px8Var.h && u(v(ub9Var)) && u(v(ub9Var2))) {
            int b = ub9Var.b();
            int b2 = ub9Var2.b();
            int indexOf = px8Var.e.l.indexOf(v(ub9Var));
            int indexOf2 = px8Var.e.l.indexOf(v(ub9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = px8Var.d;
                v0b v0bVar = px8Var.e;
                wja wjaVar = this.e;
                if (z) {
                    v0bVar.n(indexOf, indexOf2);
                    wjaVar.e.n(px8Var.e.d);
                } else {
                    if (v0bVar.q == null) {
                        v0bVar.q = v0bVar.i();
                    }
                    v0bVar.n(indexOf, indexOf2);
                }
                waVar.g3.j(b, b2);
                waVar.g3.T();
                if (px8Var.d) {
                    HashMap hashMap = tx8.V;
                    wjaVar.f(true);
                }
                e S = LaunchActivity.S();
                if ((S instanceof ProfileActivity) && (vx8Var = ((ProfileActivity) S).w0) != null) {
                    vx8Var.a();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(ub9 ub9Var, int i) {
        px8 px8Var = this.f;
        if (i == 0) {
            v0b v0bVar = px8Var.e;
            if (v0bVar != null) {
                ArrayList arrayList = v0bVar.q;
                if (arrayList != null) {
                    ArrayList i2 = v0bVar.i();
                    if (arrayList.size() == i2.size()) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            if (arrayList.get(i3) == i2.get(i3)) {
                            }
                        }
                    }
                    v0bVar.p();
                    v0bVar.q = null;
                    return;
                }
                v0bVar.q = null;
                return;
            }
            return;
        }
        wa waVar = px8Var.f;
        if (waVar != null) {
            waVar.L0(false);
        }
        if (ub9Var != null) {
            ub9Var.a.setPressed(true);
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        px8 px8Var = this.f;
        if (px8Var.h) {
            if (px8Var.e == this.e.d) {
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
    public final void r(ub9 ub9Var) {
    }
}
