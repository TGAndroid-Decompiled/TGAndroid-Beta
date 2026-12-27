package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class gt2 extends FrameLayout {
    public a a;
    public final i22 b;
    public final FrameLayout c;
    public cee d;
    public boolean e;
    public final it2 f;

    public gt2(it2 it2Var, Context context) {
        super(context);
        this.f = it2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, tzg.e(-1, -1, 119));
        i22 i22Var = new i22(getContext());
        this.b = i22Var;
        i22Var.setupColorKey(ord.U6);
        i22Var.setFadeZoneBottom(an.M(72.0f) + an.n);
        i22Var.setFadeHeightBottom(an.M(24.0f));
        i22Var.setFadeZoneTop(an.M(64.0f) + an.m);
        i22Var.a.b(-an.M(20.0f), false);
        frameLayout.addView(i22Var, tzg.g());
    }

    public final void a() {
        this.d.l(new ts2(this, (byte) 2));
        ft2 ft2Var = new ft2(this);
        ft2Var.n(350L);
        ft2Var.o(d93.h);
        ft2Var.C = false;
        ft2Var.m = false;
        this.d.setItemAnimator(ft2Var);
    }

    public float b() {
        float f = an.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            pp9 W = this.d.W(childAt);
            if (W != null) {
                lce G = this.d.j3.G(W.b());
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
            aVar.setTranslationY(Math.max(an.m, b));
        }
    }
}
