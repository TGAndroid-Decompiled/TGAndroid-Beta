package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ej1 extends FrameLayout {
    public final odc a;
    public final trb b;
    public final int c;
    public final int d;
    public final zd e;
    public final gj1 f;

    public ej1(gj1 gj1Var, Activity activity, int i, int i2, int i3, zd zdVar, trb trbVar) {
        super(activity);
        this.f = gj1Var;
        this.d = i;
        this.c = i2;
        this.b = trbVar;
        this.e = zdVar;
        odc odcVar = new odc(activity, i2, i3, true, new c(this, (byte) 25), new ce1(this, (byte) 2), null, trbVar);
        this.a = odcVar;
        setClipChildren(false);
        setClipToPadding(false);
        odcVar.setClipToPadding(false);
        odcVar.v1(hl.M(12.0f), hl.M(16.0f), false);
        odcVar.g3.r = false;
        odcVar.setCaptureSectionsDecoratorAllowed(true);
        odcVar.setOverScrollMode(0);
        addView(odcVar, rwe.c(-1.0f, -1));
        odcVar.setOnScrollListener(new dj1(this, zdVar, (byte) 0));
        n05 n05Var = gj1Var.x.d1;
        if (n05Var != null) {
            n05Var.b(odcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
