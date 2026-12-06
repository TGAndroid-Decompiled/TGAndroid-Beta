package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class vac extends ue9 {
    public final jbc a;

    public vac(jbc jbcVar) {
        this.a = jbcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        jbc jbcVar = this.a;
        uac uacVar = jbcVar.C1;
        if (i == 0) {
            jbcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (jbcVar.B0(false) > 0.0f && jbcVar.B0(false) < ul.M(96.0f) && uacVar.canScrollVertically(1) && jbcVar.E0()) {
            jbcVar.B1 = true;
            uacVar.A0(0, (int) jbcVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        jbc jbcVar = this.a;
        jbcVar.b.invalidate();
        boolean canScrollVertically = jbcVar.C1.canScrollVertically(1);
        View view = jbcVar.G1;
        Boolean bool = jbcVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        jbcVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        er8.t(animate.alpha(f), n63.h, 320L);
    }
}
