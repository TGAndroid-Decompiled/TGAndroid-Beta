package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class ny6 implements Animation.AnimationListener {
    public final byte a;
    public final xy6 b;

    public ny6(xy6 xy6Var, byte b) {
        this.a = b;
        this.b = xy6Var;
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
                xy6 xy6Var = this.b;
                OverlayListView overlayListView = xy6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jz7 jz7Var = (jz7) obj;
                    if (!jz7Var.j) {
                        jz7Var.i = overlayListView.getDrawingTime();
                        jz7Var.j = true;
                    }
                }
                xy6Var.V.postDelayed(xy6Var.F0, xy6Var.y0);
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
