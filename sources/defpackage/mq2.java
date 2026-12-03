package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class mq2 extends FrameLayout {
    public a a;
    public final l02 b;
    public final FrameLayout c;
    public qfc d;
    public boolean e;
    public final oq2 f;

    public mq2(oq2 oq2Var, Context context) {
        super(context);
        this.f = oq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, sye.e(-1, -1, 119));
        l02 l02Var = new l02(getContext());
        this.b = l02Var;
        l02Var.setupColorKey(wtb.a7);
        l02Var.setFadeZoneBottom(pl.M(72.0f) + pl.n);
        l02Var.setFadeHeightBottom(pl.M(24.0f));
        l02Var.setFadeZoneTop(pl.M(64.0f) + pl.m);
        l02Var.a.b(-pl.M(20.0f), false);
        frameLayout.addView(l02Var, sye.g());
    }

    public final void a() {
        this.d.j(new hq2(this, (byte) 1));
        lq2 lq2Var = new lq2(this);
        lq2Var.n(350L);
        lq2Var.o(k63.h);
        lq2Var.C = false;
        lq2Var.m = false;
        this.d.setItemAnimator(lq2Var);
    }

    public float b() {
        float f = pl.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            pd9 U = this.d.U(childAt);
            if (U != null) {
                cec G = this.d.g3.G(U.b());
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
            aVar.setTranslationY(Math.max(pl.m, b));
        }
    }
}
