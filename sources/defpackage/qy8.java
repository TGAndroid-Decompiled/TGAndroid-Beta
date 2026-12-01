package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class qy8 extends kx5 {
    public final cla e;
    public final ty8 f;

    public qy8(ty8 ty8Var, cla claVar) {
        this.f = ty8Var;
        this.e = claVar;
    }

    public static TL_stars.SavedStarGift v(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof g05) {
            return ((g05) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, zc9 zc9Var) {
        super.a(recyclerView, zc9Var);
        zc9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, zc9 zc9Var) {
        if (u(v(zc9Var))) {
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
    public final boolean o(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2) {
        zy8 zy8Var;
        ty8 ty8Var = this.f;
        va vaVar = ty8Var.f;
        if (ty8Var.e != null && ty8Var.h && u(v(zc9Var)) && u(v(zc9Var2))) {
            int b = zc9Var.b();
            int b2 = zc9Var2.b();
            int indexOf = ty8Var.e.l.indexOf(v(zc9Var));
            int indexOf2 = ty8Var.e.l.indexOf(v(zc9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = ty8Var.d;
                a2b a2bVar = ty8Var.e;
                cla claVar = this.e;
                if (z) {
                    a2bVar.n(indexOf, indexOf2);
                    claVar.e.n(ty8Var.e.d);
                } else {
                    if (a2bVar.q == null) {
                        a2bVar.q = a2bVar.i();
                    }
                    a2bVar.n(indexOf, indexOf2);
                }
                vaVar.g3.j(b, b2);
                vaVar.g3.T();
                if (ty8Var.d) {
                    HashMap hashMap = xy8.V;
                    claVar.f(true);
                }
                e S = LaunchActivity.S();
                if ((S instanceof ProfileActivity) && (zy8Var = ((ProfileActivity) S).w0) != null) {
                    zy8Var.a();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(zc9 zc9Var, int i) {
        ty8 ty8Var = this.f;
        if (i == 0) {
            a2b a2bVar = ty8Var.e;
            if (a2bVar != null) {
                ArrayList arrayList = a2bVar.q;
                if (arrayList != null) {
                    ArrayList i2 = a2bVar.i();
                    if (arrayList.size() == i2.size()) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            if (arrayList.get(i3) == i2.get(i3)) {
                            }
                        }
                    }
                    a2bVar.p();
                    a2bVar.q = null;
                    return;
                }
                a2bVar.q = null;
                return;
            }
            return;
        }
        va vaVar = ty8Var.f;
        if (vaVar != null) {
            vaVar.M0(false);
        }
        if (zc9Var != null) {
            zc9Var.a.setPressed(true);
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        ty8 ty8Var = this.f;
        if (ty8Var.h) {
            if (ty8Var.e == this.e.d) {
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
    public final void r(zc9 zc9Var) {
    }
}
