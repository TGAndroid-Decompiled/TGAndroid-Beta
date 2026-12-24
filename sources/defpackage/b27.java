package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class b27 implements Animation.AnimationListener {
    public final byte a;
    public final l27 b;

    public b27(l27 l27Var, byte b) {
        this.a = b;
        this.b = l27Var;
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
                l27 l27Var = this.b;
                OverlayListView overlayListView = l27Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    p48 p48Var = (p48) obj;
                    if (!p48Var.j) {
                        p48Var.i = overlayListView.getDrawingTime();
                        p48Var.j = true;
                    }
                }
                l27Var.V.postDelayed(l27Var.F0, l27Var.y0);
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
