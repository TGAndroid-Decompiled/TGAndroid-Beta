package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class dk1 extends FrameLayout {
    public final qfc a;
    public final stb b;
    public final int c;
    public final int d;
    public final ge e;
    public final fk1 f;

    public dk1(fk1 fk1Var, Activity activity, int i, int i2, int i3, ge geVar, stb stbVar) {
        super(activity);
        this.f = fk1Var;
        this.d = i;
        this.c = i2;
        this.b = stbVar;
        this.e = geVar;
        qfc qfcVar = new qfc(activity, i2, i3, true, new c(this, (byte) 25), new re1(this, (byte) 3), null, stbVar);
        this.a = qfcVar;
        setClipChildren(false);
        setClipToPadding(false);
        qfcVar.setClipToPadding(false);
        qfcVar.z1(ol.M(12.0f), ol.M(16.0f), false);
        qfcVar.g3.r = false;
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        qfcVar.setOverScrollMode(0);
        addView(qfcVar, tye.c(-1.0f, -1));
        qfcVar.setOnScrollListener(new ck1(this, geVar, (byte) 0));
        e25 e25Var = fk1Var.x.d1;
        if (e25Var != null) {
            e25Var.b(qfcVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
