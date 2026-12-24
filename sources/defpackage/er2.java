package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class er2 extends FrameLayout {
    public a a;
    public final j02 b;
    public final FrameLayout c;
    public pmc d;
    public boolean e;
    public final gr2 f;

    public er2(gr2 gr2Var, Context context) {
        super(context);
        this.f = gr2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, n6f.e(-1, -1, 119));
        j02 j02Var = new j02(getContext());
        this.b = j02Var;
        j02Var.setupColorKey(p0c.U6);
        j02Var.setFadeZoneBottom(bm.M(72.0f) + bm.n);
        j02Var.setFadeHeightBottom(bm.M(24.0f));
        j02Var.setFadeZoneTop(bm.M(64.0f) + bm.m);
        j02Var.a.b(-bm.M(20.0f), false);
        frameLayout.addView(j02Var, n6f.g());
    }

    public final void a() {
        this.d.l(new zq2(this, (byte) 1));
        dr2 dr2Var = new dr2(this);
        dr2Var.n(350L);
        dr2Var.o(a73.h);
        dr2Var.C = false;
        dr2Var.m = false;
        this.d.setItemAnimator(dr2Var);
    }

    public float b() {
        float f = bm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            cj9 W = this.d.W(childAt);
            if (W != null) {
                ykc G = this.d.g3.G(W.b());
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
            aVar.setTranslationY(Math.max(bm.m, b));
        }
    }
}
