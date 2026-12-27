package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class dm1 extends FrameLayout {
    public final cee a;
    public final krd b;
    public final int c;
    public final int d;
    public final bf e;
    public final fm1 f;

    public dm1(fm1 fm1Var, Activity activity, int i, int i2, int i3, bf bfVar, krd krdVar) {
        super(activity);
        this.f = fm1Var;
        this.d = i;
        this.c = i2;
        this.b = krdVar;
        this.e = bfVar;
        cee ceeVar = new cee(activity, i2, i3, true, new d(this, (byte) 25), new ue1(this, (byte) 5), null, krdVar);
        this.a = ceeVar;
        setClipChildren(false);
        setClipToPadding(false);
        ceeVar.setClipToPadding(false);
        ceeVar.A1(an.M(12.0f), an.M(16.0f), false);
        ceeVar.j3.r = false;
        ceeVar.setCaptureSectionsDecoratorAllowed(true);
        ceeVar.setOverScrollMode(0);
        addView(ceeVar, tzg.c(-1.0f, -1));
        ceeVar.setOnScrollListener(new cm1(this, bfVar, (byte) 0));
        ea5 ea5Var = fm1Var.y.g1;
        if (ea5Var != null) {
            ea5Var.b(ceeVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
