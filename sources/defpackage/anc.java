package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class anc extends lo9 {
    public final onc a;

    public anc(onc oncVar) {
        this.a = oncVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        onc oncVar = this.a;
        zmc zmcVar = oncVar.F1;
        if (i == 0) {
            oncVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (oncVar.C0(false) > 0.0f && oncVar.C0(false) < cn.M(96.0f) && zmcVar.canScrollVertically(1) && oncVar.F0()) {
            oncVar.E1 = true;
            zmcVar.C0(0, (int) oncVar.C0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        onc oncVar = this.a;
        oncVar.b.invalidate();
        boolean canScrollVertically = oncVar.F1.canScrollVertically(1);
        View view = oncVar.J1;
        Boolean bool = oncVar.P1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        oncVar.P1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        k09.u(animate.alpha(f), k93.h, 320L);
    }
}
