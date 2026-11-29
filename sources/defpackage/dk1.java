package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class dk1 extends FrameLayout {
    public final scc a;
    public final wqb b;
    public final int c;
    public final int d;
    public final ze e;
    public final fk1 f;

    public dk1(fk1 fk1Var, Activity activity, int i, int i2, int i3, ze zeVar, wqb wqbVar) {
        super(activity);
        this.f = fk1Var;
        this.d = i;
        this.c = i2;
        this.b = wqbVar;
        this.e = zeVar;
        scc sccVar = new scc(activity, i2, i3, true, new c(this, (byte) 25), new yc1(this, (byte) 5), null, wqbVar);
        this.a = sccVar;
        setClipChildren(false);
        setClipToPadding(false);
        sccVar.setClipToPadding(false);
        sccVar.u1(hm.L(12.0f), hm.L(16.0f), false);
        sccVar.g3.r = false;
        sccVar.setCaptureSectionsDecoratorAllowed(true);
        sccVar.setOverScrollMode(0);
        addView(sccVar, dve.c(-1.0f, -1));
        sccVar.setOnScrollListener(new ck1(this, zeVar, (byte) 0));
        o05 o05Var = fk1Var.x.d1;
        if (o05Var != null) {
            o05Var.b(sccVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
