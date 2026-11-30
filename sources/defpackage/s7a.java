package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class s7a extends z6a {
    public final jgb O;
    public final y7a P;

    public s7a(y7a y7aVar, jgb jgbVar, Context context) {
        super(context);
        this.P = y7aVar;
        this.O = jgbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new x6a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, fn2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        fgb fgbVar;
        y7a y7aVar = this.P;
        t7a t7aVar = y7aVar.F;
        if (!y7aVar.x) {
            if (t7aVar.getCurrentItem() != i) {
                try {
                    t7aVar.x(i, false);
                } catch (Throwable th) {
                    ed4.g(th, true);
                    t7aVar.getAdapter().g();
                    t7aVar.x(i, false);
                }
            }
            jgb jgbVar = this.O;
            if (jgbVar.O0 != null && (fgbVar = jgbVar.u0) != null) {
                if (i < 10) {
                    fgbVar.j(false);
                } else if (i >= this.F.size() - 10) {
                    jgbVar.u0.j(true);
                }
            }
        }
    }
}
