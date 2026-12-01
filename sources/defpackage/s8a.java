package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class s8a extends z7a {
    public final khb O;
    public final y8a P;

    public s8a(y8a y8aVar, khb khbVar, Context context) {
        super(context);
        this.P = y8aVar;
        this.O = khbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new x7a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, yn2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        ghb ghbVar;
        y8a y8aVar = this.P;
        t8a t8aVar = y8aVar.F;
        if (!y8aVar.x) {
            if (t8aVar.getCurrentItem() != i) {
                try {
                    t8aVar.x(i, false);
                } catch (Throwable th) {
                    zd4.g(th, true);
                    t8aVar.getAdapter().g();
                    t8aVar.x(i, false);
                }
            }
            khb khbVar = this.O;
            if (khbVar.O0 != null && (ghbVar = khbVar.u0) != null) {
                if (i < 10) {
                    ghbVar.j(false);
                } else if (i >= this.F.size() - 10) {
                    khbVar.u0.j(true);
                }
            }
        }
    }
}
