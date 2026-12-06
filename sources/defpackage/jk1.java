package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class jk1 extends FrameLayout {
    public final mhc a;
    public final nvb b;
    public final int c;
    public final int d;
    public final ne e;
    public final lk1 f;

    public jk1(lk1 lk1Var, Activity activity, int i, int i2, int i3, ne neVar, nvb nvbVar) {
        super(activity);
        this.f = lk1Var;
        this.d = i;
        this.c = i2;
        this.b = nvbVar;
        this.e = neVar;
        mhc mhcVar = new mhc(activity, i2, i3, true, new c(this, (byte) 25), new gf1(this, (byte) 2), null, nvbVar);
        this.a = mhcVar;
        setClipChildren(false);
        setClipToPadding(false);
        mhcVar.setClipToPadding(false);
        mhcVar.z1(ul.M(12.0f), ul.M(16.0f), false);
        mhcVar.h3.r = false;
        mhcVar.setCaptureSectionsDecoratorAllowed(true);
        mhcVar.setOverScrollMode(0);
        addView(mhcVar, n0f.c(-1.0f, -1));
        mhcVar.setOnScrollListener(new ik1(this, neVar, (byte) 0));
        t25 t25Var = lk1Var.x.d1;
        if (t25Var != null) {
            t25Var.b(mhcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
