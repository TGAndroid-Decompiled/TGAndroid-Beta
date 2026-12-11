package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class uq2 extends FrameLayout {
    public a a;
    public final q02 b;
    public final FrameLayout c;
    public whc d;
    public boolean e;
    public final wq2 f;

    public uq2(wq2 wq2Var, Context context) {
        super(context);
        this.f = wq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, b1f.e(-1, -1, 119));
        q02 q02Var = new q02(getContext());
        this.b = q02Var;
        q02Var.setupColorKey(jwb.a7);
        q02Var.setFadeZoneBottom(am.M(72.0f) + am.n);
        q02Var.setFadeHeightBottom(am.M(24.0f));
        q02Var.setFadeZoneTop(am.M(64.0f) + am.m);
        q02Var.a.b(-am.M(20.0f), false);
        frameLayout.addView(q02Var, b1f.g());
    }

    public final void a() {
        this.d.j(new pq2(this, (byte) 1));
        tq2 tq2Var = new tq2(this);
        tq2Var.n(350L);
        tq2Var.o(r63.h);
        tq2Var.C = false;
        tq2Var.m = false;
        this.d.setItemAnimator(tq2Var);
    }

    public float b() {
        float f = am.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            zf9 U = this.d.U(childAt);
            if (U != null) {
                ggc G = this.d.h3.G(U.b());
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
            aVar.setTranslationY(Math.max(am.m, b));
        }
    }
}
