package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class d8c extends lc9 {
    public final r8c a;

    public d8c(r8c r8cVar) {
        this.a = r8cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        r8c r8cVar = this.a;
        c8c c8cVar = r8cVar.C1;
        if (i == 0) {
            r8cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (r8cVar.A0(false) > 0.0f && r8cVar.A0(false) < gl.M(96.0f) && c8cVar.canScrollVertically(1) && r8cVar.D0()) {
            r8cVar.B1 = true;
            c8cVar.A0(0, (int) r8cVar.A0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        r8c r8cVar = this.a;
        r8cVar.b.invalidate();
        boolean canScrollVertically = r8cVar.C1.canScrollVertically(1);
        View view = r8cVar.G1;
        Boolean bool = r8cVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        r8cVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        vo8.t(animate.alpha(f), q53.h, 320L);
    }
}
