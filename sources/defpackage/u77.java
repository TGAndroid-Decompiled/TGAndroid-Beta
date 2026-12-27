package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class u77 implements Animation.AnimationListener {
    public final byte a;
    public final e87 b;

    public u77(e87 e87Var, byte b) {
        this.a = b;
        this.b = e87Var;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        switch (this.a) {
            case 0:
                this.b.j(true);
                return;
            default:
                return;
        }
    }

    @Override
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.a;
    }

    @Override
    public final void onAnimationStart(Animation animation) {
        switch (this.a) {
            case 0:
                return;
            default:
                e87 e87Var = this.b;
                OverlayListView overlayListView = e87Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ya8 ya8Var = (ya8) obj;
                    if (!ya8Var.j) {
                        ya8Var.i = overlayListView.getDrawingTime();
                        ya8Var.j = true;
                    }
                }
                e87Var.Y.postDelayed(e87Var.I0, e87Var.B0);
                return;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
