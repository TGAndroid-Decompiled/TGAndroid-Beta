package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ej1 extends FrameLayout {
    public final hcc a;
    public final kqb b;
    public final int c;
    public final int d;
    public final yd e;
    public final gj1 f;

    public ej1(gj1 gj1Var, Activity activity, int i, int i2, int i3, yd ydVar, kqb kqbVar) {
        super(activity);
        this.f = gj1Var;
        this.d = i;
        this.c = i2;
        this.b = kqbVar;
        this.e = ydVar;
        hcc hccVar = new hcc(activity, i2, i3, true, new c(this, (byte) 25), new td1(this, (byte) 3), null, kqbVar);
        this.a = hccVar;
        setClipChildren(false);
        setClipToPadding(false);
        hccVar.setClipToPadding(false);
        hccVar.v1(gl.M(12.0f), gl.M(16.0f), false);
        hccVar.g3.r = false;
        hccVar.setCaptureSectionsDecoratorAllowed(true);
        hccVar.setOverScrollMode(0);
        addView(hccVar, que.c(-1.0f, -1));
        hccVar.setOnScrollListener(new dj1(this, ydVar, (byte) 0));
        sz4 sz4Var = gj1Var.x.d1;
        if (sz4Var != null) {
            sz4Var.b(hccVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
