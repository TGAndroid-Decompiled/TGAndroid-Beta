package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class sq2 extends FrameLayout {
    public a a;
    public final o02 b;
    public final FrameLayout c;
    public l8f d;
    public boolean e;
    public final uq2 f;

    public sq2(uq2 uq2Var, Context context) {
        super(context);
        this.f = uq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, euh.e(-1, -1, 119));
        o02 o02Var = new o02(getContext());
        this.b = o02Var;
        o02Var.setupColorKey(yle.U6);
        o02Var.setFadeZoneBottom(nm.M(72.0f) + nm.n);
        o02Var.setFadeHeightBottom(nm.M(24.0f));
        o02Var.setFadeZoneTop(nm.M(64.0f) + nm.m);
        o02Var.a.b(-nm.M(20.0f), false);
        frameLayout.addView(o02Var, euh.g());
    }

    public final void a() {
        this.d.l(new fq2(this, (byte) 2));
        rq2 rq2Var = new rq2(this);
        rq2Var.n(350L);
        rq2Var.o(i63.h);
        rq2Var.C = false;
        rq2Var.m = false;
        this.d.setItemAnimator(rq2Var);
    }

    public float b() {
        float f = nm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            ci9 W = this.d.W(childAt);
            if (W != null) {
                v6f G = this.d.j3.G(W.b());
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
            aVar.setTranslationY(Math.max(nm.m, b));
        }
    }
}
