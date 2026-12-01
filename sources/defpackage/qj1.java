package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class qj1 extends FrameLayout {
    public final tec a;
    public final ysb b;
    public final int c;
    public final int d;
    public final yd e;
    public final sj1 f;

    public qj1(sj1 sj1Var, Activity activity, int i, int i2, int i3, yd ydVar, ysb ysbVar) {
        super(activity);
        this.f = sj1Var;
        this.d = i;
        this.c = i2;
        this.b = ysbVar;
        this.e = ydVar;
        tec tecVar = new tec(activity, i2, i3, true, new c(this, (byte) 25), new fe1(this, (byte) 3), null, ysbVar);
        this.a = tecVar;
        setClipChildren(false);
        setClipToPadding(false);
        tecVar.setClipToPadding(false);
        tecVar.y1(gl.M(12.0f), gl.M(16.0f), false);
        tecVar.g3.r = false;
        tecVar.setCaptureSectionsDecoratorAllowed(true);
        tecVar.setOverScrollMode(0);
        addView(tecVar, uxe.c(-1.0f, -1));
        tecVar.setOnScrollListener(new pj1(this, ydVar, (byte) 0));
        k15 k15Var = sj1Var.x.d1;
        if (k15Var != null) {
            k15Var.b(tecVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
