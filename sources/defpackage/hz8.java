package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class hz8 extends fy5 {
    public final rla e;
    public final kz8 f;

    public hz8(kz8 kz8Var, rla rlaVar) {
        this.f = kz8Var;
        this.e = rlaVar;
    }

    public static TL_stars.SavedStarGift v(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof b15) {
            return ((b15) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        if (u(v(pd9Var))) {
            return fy5.m(15, 0);
        }
        return fy5.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        qz8 qz8Var;
        kz8 kz8Var = this.f;
        wa waVar = kz8Var.f;
        if (kz8Var.e != null && kz8Var.h && u(v(pd9Var)) && u(v(pd9Var2))) {
            int b = pd9Var.b();
            int b2 = pd9Var2.b();
            int indexOf = kz8Var.e.l.indexOf(v(pd9Var));
            int indexOf2 = kz8Var.e.l.indexOf(v(pd9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = kz8Var.d;
                t2b t2bVar = kz8Var.e;
                rla rlaVar = this.e;
                if (z) {
                    t2bVar.n(indexOf, indexOf2);
                    rlaVar.e.n(kz8Var.e.d);
                } else {
                    if (t2bVar.q == null) {
                        t2bVar.q = t2bVar.i();
                    }
                    t2bVar.n(indexOf, indexOf2);
                }
                waVar.g3.j(b, b2);
                waVar.g3.T();
                if (kz8Var.d) {
                    HashMap hashMap = oz8.V;
                    rlaVar.f(true);
                }
                e S = LaunchActivity.S();
                if ((S instanceof ProfileActivity) && (qz8Var = ((ProfileActivity) S).w0) != null) {
                    qz8Var.a();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        kz8 kz8Var = this.f;
        if (i == 0) {
            t2b t2bVar = kz8Var.e;
            if (t2bVar != null) {
                ArrayList arrayList = t2bVar.q;
                if (arrayList != null) {
                    ArrayList i2 = t2bVar.i();
                    if (arrayList.size() == i2.size()) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            if (arrayList.get(i3) == i2.get(i3)) {
                            }
                        }
                    }
                    t2bVar.p();
                    t2bVar.q = null;
                    return;
                }
                t2bVar.q = null;
                return;
            }
            return;
        }
        wa waVar = kz8Var.f;
        if (waVar != null) {
            waVar.M0(false);
        }
        if (pd9Var != null) {
            pd9Var.a.setPressed(true);
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        kz8 kz8Var = this.f;
        if (kz8Var.h) {
            if (kz8Var.e == this.e.d) {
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
    public final void r(pd9 pd9Var) {
    }
}
