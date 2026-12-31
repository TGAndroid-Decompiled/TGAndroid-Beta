package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class v7a extends e7a {
    public final efb R;
    public final b8a S;

    public v7a(b8a b8aVar, efb efbVar, Context context) {
        super(context);
        this.S = b8aVar;
        this.R = efbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new c7a(this, (byte) 0));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, en2.p(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        afb afbVar;
        b8a b8aVar = this.S;
        w7a w7aVar = b8aVar.I;
        if (!b8aVar.x) {
            if (w7aVar.getCurrentItem() != i) {
                try {
                    w7aVar.x(i, false);
                } catch (Throwable th) {
                    qe4.g(th, true);
                    w7aVar.getAdapter().g();
                    w7aVar.x(i, false);
                }
            }
            efb efbVar = this.R;
            if (efbVar.R0 != null && (afbVar = efbVar.x0) != null) {
                if (i < 10) {
                    afbVar.c(false);
                } else if (i >= this.I.size() - 10) {
                    efbVar.x0.c(true);
                }
            }
        }
    }
}
