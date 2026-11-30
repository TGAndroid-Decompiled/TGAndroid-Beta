package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class l6a extends s5a {
    public final cfb O;
    public final r6a P;

    public l6a(r6a r6aVar, cfb cfbVar, Context context) {
        super(context);
        this.P = r6aVar;
        this.O = cfbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new q5a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, en2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        yeb yebVar;
        r6a r6aVar = this.P;
        m6a m6aVar = r6aVar.F;
        if (!r6aVar.x) {
            if (m6aVar.getCurrentItem() != i) {
                try {
                    m6aVar.x(i, false);
                } catch (Throwable th) {
                    yc4.g(th, true);
                    m6aVar.getAdapter().g();
                    m6aVar.x(i, false);
                }
            }
            cfb cfbVar = this.O;
            if (cfbVar.O0 != null && (yebVar = cfbVar.u0) != null) {
                if (i < 10) {
                    yebVar.f(false);
                } else if (i >= this.F.size() - 10) {
                    cfbVar.u0.f(true);
                }
            }
        }
    }
}
