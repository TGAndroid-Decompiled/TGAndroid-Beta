package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ek1 extends FrameLayout {
    public final qfc a;
    public final stb b;
    public final int c;
    public final int d;
    public final he e;
    public final gk1 f;

    public ek1(gk1 gk1Var, Activity activity, int i, int i2, int i3, he heVar, stb stbVar) {
        super(activity);
        this.f = gk1Var;
        this.d = i;
        this.c = i2;
        this.b = stbVar;
        this.e = heVar;
        qfc qfcVar = new qfc(activity, i2, i3, true, new c(this, (byte) 25), new se1(this, (byte) 3), null, stbVar);
        this.a = qfcVar;
        setClipChildren(false);
        setClipToPadding(false);
        qfcVar.setClipToPadding(false);
        qfcVar.z1(pl.M(12.0f), pl.M(16.0f), false);
        qfcVar.g3.r = false;
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        qfcVar.setOverScrollMode(0);
        addView(qfcVar, sye.c(-1.0f, -1));
        qfcVar.setOnScrollListener(new dk1(this, heVar, (byte) 0));
        f25 f25Var = gk1Var.x.d1;
        if (f25Var != null) {
            f25Var.b(qfcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
