package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class qq2 extends FrameLayout {
    public a a;
    public final p02 b;
    public final FrameLayout c;
    public mhc d;
    public boolean e;
    public final sq2 f;

    public qq2(sq2 sq2Var, Context context) {
        super(context);
        this.f = sq2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, n0f.e(-1, -1, 119));
        p02 p02Var = new p02(getContext());
        this.b = p02Var;
        p02Var.setupColorKey(svb.a7);
        p02Var.setFadeZoneBottom(ul.M(72.0f) + ul.n);
        p02Var.setFadeHeightBottom(ul.M(24.0f));
        p02Var.setFadeZoneTop(ul.M(64.0f) + ul.m);
        p02Var.a.b(-ul.M(20.0f), false);
        frameLayout.addView(p02Var, n0f.g());
    }

    public final void a() {
        this.d.j(new lq2(this, (byte) 1));
        pq2 pq2Var = new pq2(this);
        pq2Var.n(350L);
        pq2Var.o(n63.h);
        pq2Var.C = false;
        pq2Var.m = false;
        this.d.setItemAnimator(pq2Var);
    }

    public float b() {
        float f = ul.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            ef9 U = this.d.U(childAt);
            if (U != null) {
                yfc G = this.d.h3.G(U.b());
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
            aVar.setTranslationY(Math.max(ul.m, b));
        }
    }
}
