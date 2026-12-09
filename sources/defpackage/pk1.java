package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class pk1 extends FrameLayout {
    public final gic a;
    public final iwb b;
    public final int c;
    public final int d;
    public final be e;
    public final rk1 f;

    public pk1(rk1 rk1Var, Activity activity, int i, int i2, int i3, be beVar, iwb iwbVar) {
        super(activity);
        this.f = rk1Var;
        this.d = i;
        this.c = i2;
        this.b = iwbVar;
        this.e = beVar;
        gic gicVar = new gic(activity, i2, i3, true, new c(this, (byte) 25), new cf1(this, (byte) 3), null, iwbVar);
        this.a = gicVar;
        setClipChildren(false);
        setClipToPadding(false);
        gicVar.setClipToPadding(false);
        gicVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        gicVar.h3.r = false;
        gicVar.setCaptureSectionsDecoratorAllowed(true);
        gicVar.setOverScrollMode(0);
        addView(gicVar, k1f.c(-1.0f, -1));
        gicVar.setOnScrollListener(new ok1(this, beVar, (byte) 0));
        y35 y35Var = rk1Var.x.d1;
        if (y35Var != null) {
            y35Var.b(gicVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
