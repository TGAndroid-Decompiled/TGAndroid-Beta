package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class nla extends tka {
    public final nvb R;
    public final tla S;

    public nla(tla tlaVar, nvb nvbVar, Context context) {
        super(context);
        this.S = tlaVar;
        this.R = nvbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new rka(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, mr2.p(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        jvb jvbVar;
        tla tlaVar = this.S;
        ola olaVar = tlaVar.I;
        if (!tlaVar.x) {
            if (olaVar.getCurrentItem() != i) {
                try {
                    olaVar.x(i, false);
                } catch (Throwable th) {
                    rk4.g(th, true);
                    olaVar.getAdapter().g();
                    olaVar.x(i, false);
                }
            }
            nvb nvbVar = this.R;
            if (nvbVar.R0 != null && (jvbVar = nvbVar.x0) != null) {
                if (i < 10) {
                    jvbVar.h(false);
                } else if (i >= this.I.size() - 10) {
                    nvbVar.x0.h(true);
                }
            }
        }
    }
}
