package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class bk1 extends FrameLayout {
    public final pgf a;
    public final wue b;
    public final int c;
    public final int d;
    public final ze e;
    public final dk1 f;

    public bk1(dk1 dk1Var, Activity activity, int i, int i2, int i3, ze zeVar, wue wueVar) {
        super(activity);
        this.f = dk1Var;
        this.d = i;
        this.c = i2;
        this.b = wueVar;
        this.e = zeVar;
        pgf pgfVar = new pgf(activity, i2, i3, true, new d(this, (byte) 25), new xc1(this, (byte) 5), null, wueVar);
        this.a = pgfVar;
        setClipChildren(false);
        setClipToPadding(false);
        pgfVar.setClipToPadding(false);
        pgfVar.A1(pm.M(12.0f), pm.M(16.0f), false);
        pgfVar.j3.r = false;
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        pgfVar.setOverScrollMode(0);
        addView(pgfVar, g2i.c(-1.0f, -1));
        pgfVar.setOnScrollListener(new ak1(this, zeVar, (byte) 0));
        j35 j35Var = dk1Var.y.g1;
        if (j35Var != null) {
            j35Var.b(pgfVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
