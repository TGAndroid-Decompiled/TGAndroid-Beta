package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class k07 implements Animation.AnimationListener {
    public final byte a;
    public final u07 b;

    public k07(u07 u07Var, byte b) {
        this.a = b;
        this.b = u07Var;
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
                u07 u07Var = this.b;
                OverlayListView overlayListView = u07Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    e28 e28Var = (e28) obj;
                    if (!e28Var.j) {
                        e28Var.i = overlayListView.getDrawingTime();
                        e28Var.j = true;
                    }
                }
                u07Var.V.postDelayed(u07Var.F0, u07Var.y0);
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
