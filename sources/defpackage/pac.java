package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class pac extends ke9 {
    public final dbc a;

    public pac(dbc dbcVar) {
        this.a = dbcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        dbc dbcVar = this.a;
        oac oacVar = dbcVar.C1;
        if (i == 0) {
            dbcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (dbcVar.B0(false) > 0.0f && dbcVar.B0(false) < pl.M(96.0f) && oacVar.canScrollVertically(1) && dbcVar.E0()) {
            dbcVar.B1 = true;
            oacVar.A0(0, (int) dbcVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        dbc dbcVar = this.a;
        dbcVar.b.invalidate();
        boolean canScrollVertically = dbcVar.C1.canScrollVertically(1);
        View view = dbcVar.G1;
        Boolean bool = dbcVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        dbcVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        xq8.t(animate.alpha(f), j63.h, 320L);
    }
}
