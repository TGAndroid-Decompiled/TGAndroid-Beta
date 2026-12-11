package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class mk1 extends FrameLayout {
    public final whc a;
    public final ewb b;
    public final int c;
    public final int d;
    public final ae e;
    public final ok1 f;

    public mk1(ok1 ok1Var, Activity activity, int i, int i2, int i3, ae aeVar, ewb ewbVar) {
        super(activity);
        this.f = ok1Var;
        this.d = i;
        this.c = i2;
        this.b = ewbVar;
        this.e = aeVar;
        whc whcVar = new whc(activity, i2, i3, true, new c(this, (byte) 25), new bf1(this, (byte) 3), null, ewbVar);
        this.a = whcVar;
        setClipChildren(false);
        setClipToPadding(false);
        whcVar.setClipToPadding(false);
        whcVar.z1(am.M(12.0f), am.M(16.0f), false);
        whcVar.h3.r = false;
        whcVar.setCaptureSectionsDecoratorAllowed(true);
        whcVar.setOverScrollMode(0);
        addView(whcVar, b1f.c(-1.0f, -1));
        whcVar.setOnScrollListener(new lk1(this, aeVar, (byte) 0));
        y35 y35Var = ok1Var.y.d1;
        if (y35Var != null) {
            y35Var.b(whcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
