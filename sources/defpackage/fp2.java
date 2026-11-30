package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class fp2 extends FrameLayout {
    public a a;
    public final mz1 b;
    public final FrameLayout c;
    public odc d;
    public boolean e;
    public final hp2 f;

    public fp2(hp2 hp2Var, Context context) {
        super(context);
        this.f = hp2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, rwe.e(-1, -1, 119));
        mz1 mz1Var = new mz1(getContext());
        this.b = mz1Var;
        mz1Var.setupColorKey(xrb.a7);
        mz1Var.setFadeZoneBottom(hl.M(72.0f) + hl.n);
        mz1Var.setFadeHeightBottom(hl.M(24.0f));
        mz1Var.setFadeZoneTop(hl.M(64.0f) + hl.m);
        mz1Var.a.b(-hl.M(20.0f), false);
        frameLayout.addView(mz1Var, rwe.g());
    }

    public final void a() {
        this.d.j(new dp2(this, (byte) 0));
        ep2 ep2Var = new ep2(this);
        ep2Var.n(350L);
        ep2Var.o(v43.h);
        ep2Var.C = false;
        ep2Var.m = false;
        this.d.setItemAnimator(ep2Var);
    }

    public float b() {
        float f = hl.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            ub9 U = this.d.U(childAt);
            if (U != null) {
                acc G = this.d.g3.G(U.b());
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
            aVar.setTranslationY(Math.max(hl.m, b));
        }
    }
}
