package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class rba extends yaa {
    public final ukb O;
    public final xba P;

    public rba(xba xbaVar, ukb ukbVar, Context context) {
        super(context);
        this.P = xbaVar;
        this.O = ukbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new waa(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, vo2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        qkb qkbVar;
        xba xbaVar = this.P;
        sba sbaVar = xbaVar.F;
        if (!xbaVar.x) {
            if (sbaVar.getCurrentItem() != i) {
                try {
                    sbaVar.x(i, false);
                } catch (Throwable th) {
                    lf4.g(th, true);
                    sbaVar.getAdapter().g();
                    sbaVar.x(i, false);
                }
            }
            ukb ukbVar = this.O;
            if (ukbVar.O0 != null && (qkbVar = ukbVar.u0) != null) {
                if (i < 10) {
                    qkbVar.h(false);
                } else if (i >= this.F.size() - 10) {
                    ukbVar.u0.h(true);
                }
            }
        }
    }
}
