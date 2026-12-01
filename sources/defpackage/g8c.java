package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class g8c extends oc9 {
    public final u8c a;

    public g8c(u8c u8cVar) {
        this.a = u8cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        u8c u8cVar = this.a;
        f8c f8cVar = u8cVar.C1;
        if (i == 0) {
            u8cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (u8cVar.A0(false) > 0.0f && u8cVar.A0(false) < gl.M(96.0f) && f8cVar.canScrollVertically(1) && u8cVar.D0()) {
            u8cVar.B1 = true;
            f8cVar.A0(0, (int) u8cVar.A0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        u8c u8cVar = this.a;
        u8cVar.b.invalidate();
        boolean canScrollVertically = u8cVar.C1.canScrollVertically(1);
        View view = u8cVar.G1;
        Boolean bool = u8cVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        u8cVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        yo8.t(animate.alpha(f), q53.h, 320L);
    }
}
