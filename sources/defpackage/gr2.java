package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class gr2 extends FrameLayout {
    public a a;
    public final q02 b;
    public final FrameLayout c;
    public wjc d;
    public boolean e;
    public final ir2 f;

    public gr2(ir2 ir2Var, Context context) {
        super(context);
        this.f = ir2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, h3f.e(-1, -1, 119));
        q02 q02Var = new q02(getContext());
        this.b = q02Var;
        q02Var.setupColorKey(cyb.U6);
        q02Var.setFadeZoneBottom(bm.M(72.0f) + bm.n);
        q02Var.setFadeHeightBottom(bm.M(24.0f));
        q02Var.setFadeZoneTop(bm.M(64.0f) + bm.m);
        q02Var.a.b(-bm.M(20.0f), false);
        frameLayout.addView(q02Var, h3f.g());
    }

    public final void a() {
        this.d.k(new br2(this, (byte) 1));
        fr2 fr2Var = new fr2(this);
        fr2Var.n(350L);
        fr2Var.o(f73.h);
        fr2Var.C = false;
        fr2Var.m = false;
        this.d.setItemAnimator(fr2Var);
    }

    public float b() {
        float f = bm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            eh9 V = this.d.V(childAt);
            if (V != null) {
                gic G = this.d.h3.G(V.b());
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
