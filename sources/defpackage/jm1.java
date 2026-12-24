package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class jm1 extends FrameLayout {
    public final yuc a;
    public final h8c b;
    public final int c;
    public final int d;
    public final cf e;
    public final lm1 f;

    public jm1(lm1 lm1Var, Activity activity, int i, int i2, int i3, cf cfVar, h8c h8cVar) {
        super(activity);
        this.f = lm1Var;
        this.d = i;
        this.c = i2;
        this.b = h8cVar;
        this.e = cfVar;
        yuc yucVar = new yuc(activity, i2, i3, true, new c(this, (byte) 25), new af1(this, (byte) 5), null, h8cVar);
        this.a = yucVar;
        setClipChildren(false);
        setClipToPadding(false);
        yucVar.setClipToPadding(false);
        yucVar.A1(cn.M(12.0f), cn.M(16.0f), false);
        yucVar.j3.r = false;
        yucVar.setCaptureSectionsDecoratorAllowed(true);
        yucVar.setOverScrollMode(0);
        addView(yucVar, mgf.c(-1.0f, -1));
        yucVar.setOnScrollListener(new im1(this, cfVar, (byte) 0));
        ka5 ka5Var = lm1Var.y.g1;
        if (ka5Var != null) {
            ka5Var.b(yucVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
