package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class lb9 extends j76 {
    public final dza e;
    public final ob9 f;

    public lb9(ob9 ob9Var, dza dzaVar) {
        this.f = ob9Var;
        this.e = dzaVar;
    }

    public static TL_stars.SavedStarGift v(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof w85) {
            return ((w85) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, vp9 vp9Var) {
        super.a(recyclerView, vp9Var);
        vp9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, vp9 vp9Var) {
        if (u(v(vp9Var))) {
            return j76.m(15, 0);
        }
        return j76.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        vb9 vb9Var;
        ob9 ob9Var = this.f;
        za zaVar = ob9Var.f;
        if (ob9Var.e != null && ob9Var.h && u(v(vp9Var)) && u(v(vp9Var2))) {
            int b = vp9Var.b();
            int b2 = vp9Var2.b();
            int indexOf = ob9Var.e.l.indexOf(v(vp9Var));
            int indexOf2 = ob9Var.e.l.indexOf(v(vp9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = ob9Var.d;
                pgb pgbVar = ob9Var.e;
                dza dzaVar = this.e;
                if (z) {
                    pgbVar.o(indexOf, indexOf2);
                    dzaVar.e.o(ob9Var.e.d);
                } else {
                    if (pgbVar.q == null) {
                        pgbVar.q = pgbVar.i();
                    }
                    pgbVar.o(indexOf, indexOf2);
                }
                zaVar.j3.j(b, b2);
                zaVar.j3.T();
                if (ob9Var.d) {
                    HashMap hashMap = sb9.d0;
                    dzaVar.f(true);
                }
                e eVar = dzaVar.a;
                if ((eVar instanceof ProfileActivity) && (vb9Var = ((ProfileActivity) eVar).z0) != null) {
                    vb9Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(vp9 vp9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.P0(false);
            }
            if (vp9Var != null) {
                vp9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        ob9 ob9Var = this.f;
        if (ob9Var.h) {
            if (ob9Var.e == this.e.d) {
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
    public final void r(vp9 vp9Var) {
    }
}
