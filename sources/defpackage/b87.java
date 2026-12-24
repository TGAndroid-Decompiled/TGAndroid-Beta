package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class b87 implements Animation.AnimationListener {
    public final byte a;
    public final l87 b;

    public b87(l87 l87Var, byte b) {
        this.a = b;
        this.b = l87Var;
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
                l87 l87Var = this.b;
                OverlayListView overlayListView = l87Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cb8 cb8Var = (cb8) obj;
                    if (!cb8Var.j) {
                        cb8Var.i = overlayListView.getDrawingTime();
                        cb8Var.j = true;
                    }
                }
                l87Var.Y.postDelayed(l87Var.I0, l87Var.B0);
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
