package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class bq2 extends FrameLayout {
    public a a;
    public final i02 b;
    public final FrameLayout c;
    public scc d;
    public boolean e;
    public final dq2 f;

    public bq2(dq2 dq2Var, Context context) {
        super(context);
        this.f = dq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, dve.e(-1, -1, 119));
        i02 i02Var = new i02(getContext());
        this.b = i02Var;
        i02Var.setupColorKey(brb.a7);
        i02Var.setFadeZoneBottom(hm.L(72.0f) + hm.n);
        i02Var.setFadeHeightBottom(hm.L(24.0f));
        i02Var.setFadeZoneTop(hm.L(64.0f) + hm.m);
        i02Var.a.b(-hm.L(20.0f), false);
        frameLayout.addView(i02Var, dve.g());
    }

    public final void a() {
        this.d.j(new wp2(this, (byte) 1));
        aq2 aq2Var = new aq2(this);
        aq2Var.n(350L);
        aq2Var.o(r53.h);
        aq2Var.C = false;
        aq2Var.m = false;
        this.d.setItemAnimator(aq2Var);
    }

    public float b() {
        float f = hm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            xa9 U = this.d.U(childAt);
            if (U != null) {
                ebc G = this.d.g3.G(U.b());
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
            aVar.setTranslationY(Math.max(hm.m, b));
        }
    }
}
