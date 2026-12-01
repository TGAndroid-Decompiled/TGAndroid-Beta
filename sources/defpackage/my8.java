package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class my8 extends kx5 {
    public final yka e;
    public final py8 f;

    public my8(py8 py8Var, yka ykaVar) {
        this.f = py8Var;
        this.e = ykaVar;
    }

    public static TL_stars.SavedStarGift v(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof g05) {
            return ((g05) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, vc9 vc9Var) {
        super.a(recyclerView, vc9Var);
        vc9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, vc9 vc9Var) {
        if (u(v(vc9Var))) {
            return kx5.m(15, 0);
        }
        return kx5.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2) {
        vy8 vy8Var;
        py8 py8Var = this.f;
        va vaVar = py8Var.f;
        if (py8Var.e != null && py8Var.h && u(v(vc9Var)) && u(v(vc9Var2))) {
            int b = vc9Var.b();
            int b2 = vc9Var2.b();
            int indexOf = py8Var.e.l.indexOf(v(vc9Var));
            int indexOf2 = py8Var.e.l.indexOf(v(vc9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = py8Var.d;
                w1b w1bVar = py8Var.e;
                yka ykaVar = this.e;
                if (z) {
                    w1bVar.n(indexOf, indexOf2);
                    ykaVar.e.n(py8Var.e.d);
                } else {
                    if (w1bVar.q == null) {
                        w1bVar.q = w1bVar.i();
                    }
                    w1bVar.n(indexOf, indexOf2);
                }
                vaVar.g3.j(b, b2);
                vaVar.g3.T();
                if (py8Var.d) {
                    HashMap hashMap = ty8.V;
                    ykaVar.f(true);
                }
                e S = LaunchActivity.S();
                if ((S instanceof ProfileActivity) && (vy8Var = ((ProfileActivity) S).w0) != null) {
                    vy8Var.a();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(vc9 vc9Var, int i) {
        py8 py8Var = this.f;
        if (i == 0) {
            w1b w1bVar = py8Var.e;
            if (w1bVar != null) {
                ArrayList arrayList = w1bVar.q;
                if (arrayList != null) {
                    ArrayList i2 = w1bVar.i();
                    if (arrayList.size() == i2.size()) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            if (arrayList.get(i3) == i2.get(i3)) {
                            }
                        }
                    }
                    w1bVar.p();
                    w1bVar.q = null;
                    return;
                }
                w1bVar.q = null;
                return;
            }
            return;
        }
        va vaVar = py8Var.f;
        if (vaVar != null) {
            vaVar.M0(false);
        }
        if (vc9Var != null) {
            vc9Var.a.setPressed(true);
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        py8 py8Var = this.f;
        if (py8Var.h) {
            if (py8Var.e == this.e.d) {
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
    public final void r(vc9 vc9Var) {
    }
}
