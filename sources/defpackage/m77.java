package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class m77 implements Animation.AnimationListener {
    public final byte a;
    public final w77 b;

    public m77(w77 w77Var, byte b) {
        this.a = b;
        this.b = w77Var;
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
                w77 w77Var = this.b;
                OverlayListView overlayListView = w77Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fa8 fa8Var = (fa8) obj;
                    if (!fa8Var.j) {
                        fa8Var.i = overlayListView.getDrawingTime();
                        fa8Var.j = true;
                    }
                }
                w77Var.Y.postDelayed(w77Var.I0, w77Var.B0);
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
