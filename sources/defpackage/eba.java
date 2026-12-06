package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class eba extends kaa {
    public final dkb O;
    public final kba P;

    public eba(kba kbaVar, dkb dkbVar, Context context) {
        super(context);
        this.P = kbaVar;
        this.O = dkbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new iaa(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, qo2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        zjb zjbVar;
        kba kbaVar = this.P;
        fba fbaVar = kbaVar.F;
        if (!kbaVar.x) {
            if (fbaVar.getCurrentItem() != i) {
                try {
                    fbaVar.x(i, false);
                } catch (Throwable th) {
                    if4.g(th, true);
                    fbaVar.getAdapter().g();
                    fbaVar.x(i, false);
                }
            }
            dkb dkbVar = this.O;
            if (dkbVar.O0 != null && (zjbVar = dkbVar.u0) != null) {
                if (i < 10) {
                    zjbVar.h(false);
                } else if (i >= this.F.size() - 10) {
                    dkbVar.u0.h(true);
                }
            }
        }
    }
}
