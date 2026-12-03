package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class l9a extends s8a {
    public final hib O;
    public final r9a P;

    public l9a(r9a r9aVar, hib hibVar, Context context) {
        super(context);
        this.P = r9aVar;
        this.O = hibVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new q8a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, mo2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        dib dibVar;
        r9a r9aVar = this.P;
        m9a m9aVar = r9aVar.F;
        if (!r9aVar.x) {
            if (m9aVar.getCurrentItem() != i) {
                try {
                    m9aVar.x(i, false);
                } catch (Throwable th) {
                    ve4.g(th, true);
                    m9aVar.getAdapter().g();
                    m9aVar.x(i, false);
                }
            }
            hib hibVar = this.O;
            if (hibVar.O0 != null && (dibVar = hibVar.u0) != null) {
                if (i < 10) {
                    dibVar.j(false);
                } else if (i >= this.F.size() - 10) {
                    hibVar.u0.j(true);
                }
            }
        }
    }
}
