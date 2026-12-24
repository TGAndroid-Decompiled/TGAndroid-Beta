package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class hoc extends lp9 {
    public final voc a;

    public hoc(voc vocVar) {
        this.a = vocVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        voc vocVar = this.a;
        goc gocVar = vocVar.F1;
        if (i == 0) {
            vocVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (vocVar.C0(false) > 0.0f && vocVar.C0(false) < cn.M(96.0f) && gocVar.canScrollVertically(1) && vocVar.F0()) {
            vocVar.E1 = true;
            gocVar.C0(0, (int) vocVar.C0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        voc vocVar = this.a;
        vocVar.b.invalidate();
        boolean canScrollVertically = vocVar.F1.canScrollVertically(1);
        View view = vocVar.J1;
        Boolean bool = vocVar.P1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        vocVar.P1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        j19.u(animate.alpha(f), m93.h, 320L);
    }
}
