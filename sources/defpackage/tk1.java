package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class tk1 extends FrameLayout {
    public final l8f a;
    public final ule b;
    public final int c;
    public final int d;
    public final xe e;
    public final vk1 f;

    public tk1(vk1 vk1Var, Activity activity, int i, int i2, int i3, xe xeVar, ule uleVar) {
        super(activity);
        this.f = vk1Var;
        this.d = i;
        this.c = i2;
        this.b = uleVar;
        this.e = xeVar;
        l8f l8fVar = new l8f(activity, i2, i3, true, new d(this, (byte) 25), new md1(this, (byte) 5), null, uleVar);
        this.a = l8fVar;
        setClipChildren(false);
        setClipToPadding(false);
        l8fVar.setClipToPadding(false);
        l8fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
        l8fVar.j3.r = false;
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        l8fVar.setOverScrollMode(0);
        addView(l8fVar, euh.c(-1.0f, -1));
        l8fVar.setOnScrollListener(new sk1(this, xeVar, (byte) 0));
        d65 d65Var = vk1Var.y.g1;
        if (d65Var != null) {
            d65Var.b(l8fVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
