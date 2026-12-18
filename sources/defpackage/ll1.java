package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ll1 extends FrameLayout {
    public final qsc a;
    public final f6c b;
    public final int c;
    public final int d;
    public final ce e;
    public final nl1 f;

    public ll1(nl1 nl1Var, Activity activity, int i, int i2, int i3, ce ceVar, f6c f6cVar) {
        super(activity);
        this.f = nl1Var;
        this.d = i;
        this.c = i2;
        this.b = f6cVar;
        this.e = ceVar;
        qsc qscVar = new qsc(activity, i2, i3, true, new c(this, (byte) 25), new wf1(this, (byte) 3), null, f6cVar);
        this.a = qscVar;
        setClipChildren(false);
        setClipToPadding(false);
        qscVar.setClipToPadding(false);
        qscVar.z1(cm.M(12.0f), cm.M(16.0f), false);
        qscVar.k3.r = false;
        qscVar.setCaptureSectionsDecoratorAllowed(true);
        qscVar.setOverScrollMode(0);
        addView(qscVar, zdf.c(-1.0f, -1));
        qscVar.setOnScrollListener(new kl1(this, ceVar, (byte) 0));
        b95 b95Var = nl1Var.y.g1;
        if (b95Var != null) {
            b95Var.b(qscVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.k3.O(false);
    }
}
