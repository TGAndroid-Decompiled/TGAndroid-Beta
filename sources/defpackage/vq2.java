package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class vq2 extends FrameLayout {
    public a a;
    public final t02 b;
    public final FrameLayout c;
    public gic d;
    public boolean e;
    public final xq2 f;

    public vq2(xq2 xq2Var, Context context) {
        super(context);
        this.f = xq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, k1f.e(-1, -1, 119));
        t02 t02Var = new t02(getContext());
        this.b = t02Var;
        t02Var.setupColorKey(nwb.a7);
        t02Var.setFadeZoneBottom(bm.M(72.0f) + bm.n);
        t02Var.setFadeHeightBottom(bm.M(24.0f));
        t02Var.setFadeZoneTop(bm.M(64.0f) + bm.m);
        t02Var.a.b(-bm.M(20.0f), false);
        frameLayout.addView(t02Var, k1f.g());
    }

    public final void a() {
        this.d.j(new qq2(this, (byte) 1));
        uq2 uq2Var = new uq2(this);
        uq2Var.n(350L);
        uq2Var.o(t63.h);
        uq2Var.C = false;
        uq2Var.m = false;
        this.d.setItemAnimator(uq2Var);
    }

    public float b() {
        float f = bm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            ig9 U = this.d.U(childAt);
            if (U != null) {
                sgc G = this.d.h3.G(U.b());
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
