package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class vka extends bka {
    public final kub R;
    public final bla S;

    public vka(bla blaVar, kub kubVar, Context context) {
        super(context);
        this.S = blaVar;
        this.R = kubVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new zja(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, lq2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        gub gubVar;
        bla blaVar = this.S;
        wka wkaVar = blaVar.I;
        if (!blaVar.x) {
            if (wkaVar.getCurrentItem() != i) {
                try {
                    wkaVar.x(i, false);
                } catch (Throwable th) {
                    pj4.g(th, true);
                    wkaVar.getAdapter().g();
                    wkaVar.x(i, false);
                }
            }
            kub kubVar = this.R;
            if (kubVar.R0 != null && (gubVar = kubVar.x0) != null) {
                if (i < 10) {
                    gubVar.h(false);
                } else if (i >= this.I.size() - 10) {
                    kubVar.x0.h(true);
                }
            }
        }
    }
}
