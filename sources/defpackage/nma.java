package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class nma extends ula {
    public final lwb R;
    public final tma S;

    public nma(tma tmaVar, lwb lwbVar, Context context) {
        super(context);
        this.S = tmaVar;
        this.R = lwbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new sla(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, or2.p(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        hwb hwbVar;
        tma tmaVar = this.S;
        oma omaVar = tmaVar.I;
        if (!tmaVar.x) {
            if (omaVar.getCurrentItem() != i) {
                try {
                    omaVar.x(i, false);
                } catch (Throwable th) {
                    tk4.g(th, true);
                    omaVar.getAdapter().g();
                    omaVar.x(i, false);
                }
            }
            lwb lwbVar = this.R;
            if (lwbVar.R0 != null && (hwbVar = lwbVar.x0) != null) {
                if (i < 10) {
                    hwbVar.h(false);
                } else if (i >= this.I.size() - 10) {
                    lwbVar.x0.h(true);
                }
            }
        }
    }
}
