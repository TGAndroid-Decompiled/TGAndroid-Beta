package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class lq2 extends FrameLayout {
    public a a;
    public final k02 b;
    public final FrameLayout c;
    public pfc d;
    public boolean e;
    public final nq2 f;

    public lq2(nq2 nq2Var, Context context) {
        super(context);
        this.f = nq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, sye.e(-1, -1, 119));
        k02 k02Var = new k02(getContext());
        this.b = k02Var;
        k02Var.setupColorKey(wtb.a7);
        k02Var.setFadeZoneBottom(ol.M(72.0f) + ol.n);
        k02Var.setFadeHeightBottom(ol.M(24.0f));
        k02Var.setFadeZoneTop(ol.M(64.0f) + ol.m);
        k02Var.a.b(-ol.M(20.0f), false);
        frameLayout.addView(k02Var, sye.g());
    }

    public final void a() {
        this.d.j(new gq2(this, (byte) 1));
        kq2 kq2Var = new kq2(this);
        kq2Var.n(350L);
        kq2Var.o(j63.h);
        kq2Var.C = false;
        kq2Var.m = false;
        this.d.setItemAnimator(kq2Var);
    }

    public float b() {
        float f = ol.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            od9 U = this.d.U(childAt);
            if (U != null) {
                bec G = this.d.g3.G(U.b());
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
            aVar.setTranslationY(Math.max(ol.m, b));
        }
    }
}
