package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class e27 implements Animation.AnimationListener {
    public final byte a;
    public final n27 b;

    public e27(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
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
                n27 n27Var = this.b;
                OverlayListView overlayListView = n27Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    y48 y48Var = (y48) obj;
                    if (!y48Var.j) {
                        y48Var.i = overlayListView.getDrawingTime();
                        y48Var.j = true;
                    }
                }
                n27Var.Y.postDelayed(n27Var.I0, n27Var.B0);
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
