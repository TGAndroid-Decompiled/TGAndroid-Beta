package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class pk1 extends FrameLayout {
    public final wjc a;
    public final yxb b;
    public final int c;
    public final int d;
    public final be e;
    public final rk1 f;

    public pk1(rk1 rk1Var, Activity activity, int i, int i2, int i3, be beVar, yxb yxbVar) {
        super(activity);
        this.f = rk1Var;
        this.d = i;
        this.c = i2;
        this.b = yxbVar;
        this.e = beVar;
        wjc wjcVar = new wjc(activity, i2, i3, true, new c(this, (byte) 25), new ff1(this, (byte) 3), null, yxbVar);
        this.a = wjcVar;
        setClipChildren(false);
        setClipToPadding(false);
        wjcVar.setClipToPadding(false);
        wjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        wjcVar.h3.r = false;
        wjcVar.setCaptureSectionsDecoratorAllowed(true);
        wjcVar.setOverScrollMode(0);
        addView(wjcVar, h3f.c(-1.0f, -1));
        wjcVar.setOnScrollListener(new ok1(this, beVar, (byte) 0));
        l45 l45Var = rk1Var.y.d1;
        if (l45Var != null) {
            l45Var.b(wjcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
