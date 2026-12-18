package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class ls2 extends FrameLayout {
    public a a;
    public final s12 b;
    public final FrameLayout c;
    public qsc d;
    public boolean e;
    public final ns2 f;

    public ls2(ns2 ns2Var, Context context) {
        super(context);
        this.f = ns2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, zdf.e(-1, -1, 119));
        s12 s12Var = new s12(getContext());
        this.b = s12Var;
        s12Var.setupColorKey(j6c.U6);
        s12Var.setFadeZoneBottom(cm.M(72.0f) + cm.n);
        s12Var.setFadeHeightBottom(cm.M(24.0f));
        s12Var.setFadeZoneTop(cm.M(64.0f) + cm.m);
        s12Var.a.b(-cm.M(20.0f), false);
        frameLayout.addView(s12Var, zdf.g());
    }

    public final void a() {
        this.d.l(new gs2(this, (byte) 1));
        ks2 ks2Var = new ks2(this);
        ks2Var.n(350L);
        ks2Var.o(i83.h);
        ks2Var.C = false;
        ks2Var.m = false;
        this.d.setItemAnimator(ks2Var);
    }

    public float b() {
        float f = cm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            co9 W = this.d.W(childAt);
            if (W != null) {
                zqc G = this.d.k3.G(W.b());
                if (G != null && G.d != 99) {
                    f = Math.min(childAt.getY() + this.c.getPaddingTop(), f);
                }
            }
        }
        return f;
    }

    public void c() {
        float b = b();
        a aVar = this.a;
        if (aVar != null) {
            aVar.setTranslationY(Math.max(cm.m, b));
        }
    }
}
