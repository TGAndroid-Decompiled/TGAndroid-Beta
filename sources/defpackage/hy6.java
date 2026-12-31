package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class hy6 implements Animation.AnimationListener {
    public final byte a;
    public final qy6 b;

    public hy6(qy6 qy6Var, byte b) {
        this.a = b;
        this.b = qy6Var;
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
                qy6 qy6Var = this.b;
                OverlayListView overlayListView = qy6Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    o08 o08Var = (o08) obj;
                    if (!o08Var.j) {
                        o08Var.i = overlayListView.getDrawingTime();
                        o08Var.j = true;
                    }
                }
                qy6Var.Y.postDelayed(qy6Var.I0, qy6Var.B0);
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
