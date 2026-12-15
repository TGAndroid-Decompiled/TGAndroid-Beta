package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class pk1 extends FrameLayout {
    public final akc a;
    public final cyb b;
    public final int c;
    public final int d;
    public final be e;
    public final rk1 f;

    public pk1(rk1 rk1Var, Activity activity, int i, int i2, int i3, be beVar, cyb cybVar) {
        super(activity);
        this.f = rk1Var;
        this.d = i;
        this.c = i2;
        this.b = cybVar;
        this.e = beVar;
        akc akcVar = new akc(activity, i2, i3, true, new c(this, (byte) 25), new ff1(this, (byte) 3), null, cybVar);
        this.a = akcVar;
        setClipChildren(false);
        setClipToPadding(false);
        akcVar.setClipToPadding(false);
        akcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        akcVar.h3.r = false;
        akcVar.setCaptureSectionsDecoratorAllowed(true);
        akcVar.setOverScrollMode(0);
        addView(akcVar, l3f.c(-1.0f, -1));
        akcVar.setOnScrollListener(new ok1(this, beVar, (byte) 0));
        o45 o45Var = rk1Var.y.d1;
        if (o45Var != null) {
            o45Var.b(akcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
