package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class v07 implements Animation.AnimationListener {
    public final byte a;
    public final f17 b;

    public v07(f17 f17Var, byte b) {
        this.a = b;
        this.b = f17Var;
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
                f17 f17Var = this.b;
                OverlayListView overlayListView = f17Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    z28 z28Var = (z28) obj;
                    if (!z28Var.j) {
                        z28Var.i = overlayListView.getDrawingTime();
                        z28Var.j = true;
                    }
                }
                f17Var.V.postDelayed(f17Var.F0, f17Var.y0);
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
