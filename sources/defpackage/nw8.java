package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class nw8 extends ew5 {
    public final xia e;
    public final qw8 f;

    public nw8(qw8 qw8Var, xia xiaVar) {
        this.f = qw8Var;
        this.e = xiaVar;
    }

    public static TL_stars.SavedStarGift v(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof lz4) {
            return ((lz4) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        super.a(recyclerView, xa9Var);
        xa9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, xa9 xa9Var) {
        if (u(v(xa9Var))) {
            return ew5.m(15, 0);
        }
        return ew5.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        ww8 ww8Var;
        qw8 qw8Var = this.f;
        wa waVar = qw8Var.f;
        if (qw8Var.e != null && qw8Var.h && u(v(xa9Var)) && u(v(xa9Var2))) {
            int b = xa9Var.b();
            int b2 = xa9Var2.b();
            int indexOf = qw8Var.e.l.indexOf(v(xa9Var));
            int indexOf2 = qw8Var.e.l.indexOf(v(xa9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = qw8Var.d;
                vza vzaVar = qw8Var.e;
                xia xiaVar = this.e;
                if (z) {
                    vzaVar.n(indexOf, indexOf2);
                    xiaVar.e.n(qw8Var.e.d);
                } else {
                    if (vzaVar.q == null) {
                        vzaVar.q = vzaVar.i();
                    }
                    vzaVar.n(indexOf, indexOf2);
                }
                waVar.g3.j(b, b2);
                waVar.g3.T();
                if (qw8Var.d) {
                    HashMap hashMap = uw8.V;
                    xiaVar.f(true);
                }
                e S = LaunchActivity.S();
                if ((S instanceof ProfileActivity) && (ww8Var = ((ProfileActivity) S).w0) != null) {
                    ww8Var.a();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(xa9 xa9Var, int i) {
        qw8 qw8Var = this.f;
        if (i == 0) {
            vza vzaVar = qw8Var.e;
            if (vzaVar != null) {
                ArrayList arrayList = vzaVar.q;
                if (arrayList != null) {
                    ArrayList i2 = vzaVar.i();
                    if (arrayList.size() == i2.size()) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            if (arrayList.get(i3) == i2.get(i3)) {
                            }
                        }
                    }
                    vzaVar.p();
                    vzaVar.q = null;
                    return;
                }
                vzaVar.q = null;
                return;
            }
            return;
        }
        wa waVar = qw8Var.f;
        if (waVar != null) {
            waVar.K0(false);
        }
        if (xa9Var != null) {
            xa9Var.a.setPressed(true);
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        qw8 qw8Var = this.f;
        if (qw8Var.h) {
            if (qw8Var.e == this.e.d) {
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
    public final void r(xa9 xa9Var) {
    }
}
