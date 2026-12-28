package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class dca extends kba {
    public final qkb R;
    public final jca S;

    public dca(jca jcaVar, qkb qkbVar, Context context) {
        super(context);
        this.S = jcaVar;
        this.R = qkbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new iba(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, ro2.p(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        mkb mkbVar;
        jca jcaVar = this.S;
        eca ecaVar = jcaVar.I;
        if (!jcaVar.x) {
            if (ecaVar.getCurrentItem() != i) {
                try {
                    ecaVar.x(i, false);
                } catch (Throwable th) {
                    tg4.g(th, true);
                    ecaVar.getAdapter().g();
                    ecaVar.x(i, false);
                }
            }
            qkb qkbVar = this.R;
            if (qkbVar.R0 != null && (mkbVar = qkbVar.x0) != null) {
                if (i < 10) {
                    mkbVar.c(false);
                } else if (i >= this.I.size() - 10) {
                    qkbVar.x0.c(true);
                }
            }
        }
    }
}
