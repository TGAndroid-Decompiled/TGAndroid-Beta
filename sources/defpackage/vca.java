package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class vca extends cca {
    public final gmb O;
    public final bda P;

    public vca(bda bdaVar, gmb gmbVar, Context context) {
        super(context);
        this.P = bdaVar;
        this.O = gmbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new aca(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, hp2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        cmb cmbVar;
        bda bdaVar = this.P;
        wca wcaVar = bdaVar.F;
        if (!bdaVar.x) {
            if (wcaVar.getCurrentItem() != i) {
                try {
                    wcaVar.x(i, false);
                } catch (Throwable th) {
                    zf4.g(th, true);
                    wcaVar.getAdapter().g();
                    wcaVar.x(i, false);
                }
            }
            gmb gmbVar = this.O;
            if (gmbVar.O0 != null && (cmbVar = gmbVar.u0) != null) {
                if (i < 10) {
                    cmbVar.i(false);
                } else if (i >= this.F.size() - 10) {
                    gmbVar.u0.i(true);
                }
            }
        }
    }
}
