package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class mk1 extends FrameLayout {
    public final pmc a;
    public final k0c b;
    public final int c;
    public final int d;
    public final be e;
    public final ok1 f;

    public mk1(ok1 ok1Var, Activity activity, int i, int i2, int i3, be beVar, k0c k0cVar) {
        super(activity);
        this.f = ok1Var;
        this.d = i;
        this.c = i2;
        this.b = k0cVar;
        this.e = beVar;
        pmc pmcVar = new pmc(activity, i2, i3, true, new c(this, (byte) 25), new bf1(this, (byte) 3), null, k0cVar);
        this.a = pmcVar;
        setClipChildren(false);
        setClipToPadding(false);
        pmcVar.setClipToPadding(false);
        pmcVar.A1(bm.M(12.0f), bm.M(16.0f), false);
        pmcVar.g3.r = false;
        pmcVar.setCaptureSectionsDecoratorAllowed(true);
        pmcVar.setOverScrollMode(0);
        addView(pmcVar, n6f.c(-1.0f, -1));
        pmcVar.setOnScrollListener(new lk1(this, beVar, (byte) 0));
        x45 x45Var = ok1Var.y.d1;
        if (x45Var != null) {
            x45Var.b(pmcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
