package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class i8c extends pc9 {
    public final w8c a;

    public i8c(w8c w8cVar) {
        this.a = w8cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        w8c w8cVar = this.a;
        h8c h8cVar = w8cVar.C1;
        if (i == 0) {
            w8cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (w8cVar.A0(false) > 0.0f && w8cVar.A0(false) < gl.M(96.0f) && h8cVar.canScrollVertically(1) && w8cVar.D0()) {
            w8cVar.B1 = true;
            h8cVar.A0(0, (int) w8cVar.A0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        w8c w8cVar = this.a;
        w8cVar.b.invalidate();
        boolean canScrollVertically = w8cVar.C1.canScrollVertically(1);
        View view = w8cVar.G1;
        Boolean bool = w8cVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        w8cVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zo8.t(animate.alpha(f), q53.h, 320L);
    }
}
