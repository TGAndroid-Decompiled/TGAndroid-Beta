package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class q67 implements Animation.AnimationListener {
    public final byte a;
    public final a77 b;

    public q67(a77 a77Var, byte b) {
        this.a = b;
        this.b = a77Var;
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
                a77 a77Var = this.b;
                OverlayListView overlayListView = a77Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    n98 n98Var = (n98) obj;
                    if (!n98Var.j) {
                        n98Var.i = overlayListView.getDrawingTime();
                        n98Var.j = true;
                    }
                }
                a77Var.Y.postDelayed(a77Var.I0, a77Var.B0);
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
