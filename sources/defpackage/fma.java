package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class fma extends mla {
    public final ewb R;
    public final lma S;

    public fma(lma lmaVar, ewb ewbVar, Context context) {
        super(context);
        this.S = lmaVar;
        this.R = ewbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new kla(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, gr2.p(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        awb awbVar;
        lma lmaVar = this.S;
        gma gmaVar = lmaVar.I;
        if (!lmaVar.x) {
            if (gmaVar.getCurrentItem() != i) {
                try {
                    gmaVar.x(i, false);
                } catch (Throwable th) {
                    mk4.g(th, true);
                    gmaVar.getAdapter().g();
                    gmaVar.x(i, false);
                }
            }
            ewb ewbVar = this.R;
            if (ewbVar.R0 != null && (awbVar = ewbVar.x0) != null) {
                if (i < 10) {
                    awbVar.g(false);
                } else if (i >= this.I.size() - 10) {
                    ewbVar.x0.g(true);
                }
            }
        }
    }
}
