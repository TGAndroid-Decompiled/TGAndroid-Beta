package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class pk1 extends FrameLayout {
    public final pjc a;
    public final rxb b;
    public final int c;
    public final int d;
    public final be e;
    public final rk1 f;

    public pk1(rk1 rk1Var, Activity activity, int i, int i2, int i3, be beVar, rxb rxbVar) {
        super(activity);
        this.f = rk1Var;
        this.d = i;
        this.c = i2;
        this.b = rxbVar;
        this.e = beVar;
        pjc pjcVar = new pjc(activity, i2, i3, true, new c(this, (byte) 25), new ff1(this, (byte) 3), null, rxbVar);
        this.a = pjcVar;
        setClipChildren(false);
        setClipToPadding(false);
        pjcVar.setClipToPadding(false);
        pjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        pjcVar.h3.r = false;
        pjcVar.setCaptureSectionsDecoratorAllowed(true);
        pjcVar.setOverScrollMode(0);
        addView(pjcVar, x2f.c(-1.0f, -1));
        pjcVar.setOnScrollListener(new ok1(this, beVar, (byte) 0));
        j45 j45Var = rk1Var.y.d1;
        if (j45Var != null) {
            j45Var.b(pjcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
