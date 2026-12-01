package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class qj1 extends FrameLayout {
    public final qec a;
    public final vsb b;
    public final int c;
    public final int d;
    public final yd e;
    public final sj1 f;

    public qj1(sj1 sj1Var, Activity activity, int i, int i2, int i3, yd ydVar, vsb vsbVar) {
        super(activity);
        this.f = sj1Var;
        this.d = i;
        this.c = i2;
        this.b = vsbVar;
        this.e = ydVar;
        qec qecVar = new qec(activity, i2, i3, true, new c(this, (byte) 25), new fe1(this, (byte) 3), null, vsbVar);
        this.a = qecVar;
        setClipChildren(false);
        setClipToPadding(false);
        qecVar.setClipToPadding(false);
        qecVar.y1(gl.M(12.0f), gl.M(16.0f), false);
        qecVar.g3.r = false;
        qecVar.setCaptureSectionsDecoratorAllowed(true);
        qecVar.setOverScrollMode(0);
        addView(qecVar, rxe.c(-1.0f, -1));
        qecVar.setOnScrollListener(new pj1(this, ydVar, (byte) 0));
        j15 j15Var = sj1Var.x.d1;
        if (j15Var != null) {
            j15Var.b(qecVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
