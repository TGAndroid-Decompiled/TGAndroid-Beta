package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hb9 extends b76 {
    public final uya e;
    public final kb9 f;

    public hb9(kb9 kb9Var, uya uyaVar) {
        this.f = kb9Var;
        this.e = uyaVar;
    }

    public static TL_stars.SavedStarGift v(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof r85) {
            return ((r85) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, pp9 pp9Var) {
        super.a(recyclerView, pp9Var);
        pp9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        if (u(v(pp9Var))) {
            return b76.m(15, 0);
        }
        return b76.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        rb9 rb9Var;
        kb9 kb9Var = this.f;
        za zaVar = kb9Var.f;
        if (kb9Var.e != null && kb9Var.h && u(v(pp9Var)) && u(v(pp9Var2))) {
            int b = pp9Var.b();
            int b2 = pp9Var2.b();
            int indexOf = kb9Var.e.l.indexOf(v(pp9Var));
            int indexOf2 = kb9Var.e.l.indexOf(v(pp9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = kb9Var.d;
                jgb jgbVar = kb9Var.e;
                uya uyaVar = this.e;
                if (z) {
                    jgbVar.o(indexOf, indexOf2);
                    uyaVar.e.o(kb9Var.e.d);
                } else {
                    if (jgbVar.q == null) {
                        jgbVar.q = jgbVar.i();
                    }
                    jgbVar.o(indexOf, indexOf2);
                }
                zaVar.j3.j(b, b2);
                zaVar.j3.T();
                if (kb9Var.d) {
                    HashMap hashMap = ob9.d0;
                    uyaVar.f(true);
                }
                e eVar = uyaVar.a;
                if ((eVar instanceof ProfileActivity) && (rb9Var = ((ProfileActivity) eVar).z0) != null) {
                    rb9Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.P0(false);
            }
            if (pp9Var != null) {
                pp9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        kb9 kb9Var = this.f;
        if (kb9Var.h) {
            if (kb9Var.e == this.e.d) {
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
    public final void r(pp9 pp9Var) {
    }
}
